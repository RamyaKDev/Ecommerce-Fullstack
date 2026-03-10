package com.ecommapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommapp.exception.ProductNotFoundException;
import com.ecommapp.model.Product;
import com.ecommapp.model.ProductDto;
import com.ecommapp.repository.IProductRepository;
@Service
public class ProductServiceImpl implements IProductService {
	@Autowired
	private IProductRepository productRepository;
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
    private ChatClient chatClient;
	
	 @Autowired
	    private AiImageGeneratorService aiImageGenService;
	
	@Override
	public void addProduct(ProductDto productDto) {
		Product product=mapper.map(productDto,Product.class);
		productRepository.save(product);
	}

	@Override
	public void updateProduct(ProductDto productDto) {
		Product product=mapper.map(productDto,Product.class);
		productRepository.save(product);
		
	}

	@Override
	public void deleteProduct(int productId) {
		productRepository.deleteById(productId);
		
	}

	@Override
	public ProductDto getById(int productId) throws ProductNotFoundException {
		Product product=productRepository.findById(productId)
				.orElseThrow(()->new ProductNotFoundException("invalid productid"));
		
		return mapper.map(product,ProductDto.class);
	}


	@Override
	public List<ProductDto> getAll() {
		List<Product> products = productRepository.findAll();
		return products.stream().map(product -> mapper.map(product, ProductDto.class))
						 .sorted((p1,p2)->p1.getProductName().compareTo(p2.getProductName()))
				         .collect(Collectors.toList());

	}


	@Override
	public List<ProductDto> getByBrand(String brand) throws ProductNotFoundException {
		List<Product> products = productRepository.findByBrand(brand);
		if (products.isEmpty())
			throw new ProductNotFoundException("brand not found");
		return products.stream().map(product -> mapper.map(product, ProductDto.class)).collect(Collectors.toList());
		
	}

	@Override
	public List<ProductDto> getByCategory(String category) throws ProductNotFoundException {
		List<Product> products = productRepository.findByCategory(category);
		if (products.isEmpty())
			throw new ProductNotFoundException("category not found");
		return products.stream().map(product -> mapper.map(product, ProductDto.class)).collect(Collectors.toList());
	}

	@Override
	public List<ProductDto> getByCatLessPrice(String category, double price) throws ProductNotFoundException {
		List<Product> products = productRepository.findByCategoryPrice(category, price);
		if (products.isEmpty())
			throw new ProductNotFoundException("products with category and price with less amount not available");
		return products.stream().map(product -> mapper.map(product, ProductDto.class)).collect(Collectors.toList());
	}

	@Override
	@Transactional
	public void updateProductPrice(int productId, double price) {
		productRepository.updateProduct(productId, price);
	}

	 public String generateDescription(String name, String category) {

	        String descPrompt = String.format("""
	                
	                Write a concise and professional product description for an e-commerce listing.
	                
	                Product Name: %s
	                Category: %s
	                
	                Keep it simple, engaging, and highlight its primary features or benefits.
	                Avoid technical jargon and keep it customer-friendly.
	                Limit the description to 250 characters maximum.
	                
	                """, name , category );

	        String desc = chatClient.prompt(descPrompt)
	                .call()
	                .chatResponse()
	                .getResult()
	                .getOutput()
	                .getText();

	        return desc;
	        //return "test description";
	    }
	 
	   public byte[] generateImage(String name, String category, String description) {

	        String imagePrompt = String.format("""
	                Generate a highly realistic, professional-grade e-commerce product image.
	                
	                     Product Details:
	                     - Category: %s
	                     - Name: '%s'
	                     - Description: %s
	                
	                     Requirements:
	                     - Use a clean, minimalistic, white or very light grey background.
	                     - Ensure the product is well-lit with soft, natural-looking lighting.
	                     - Add realistic shadows and soft reflections to ground the product naturally.
	                     - No humans, brand logos, watermarks, or text overlays should be visible.
	                     - Showcase the product from its most flattering angle that highlights key features.
	                     - Ensure the product occupies a prominent position in the frame, centered or slightly off-centered.
	                     - Maintain a high resolution and sharpness, ensuring all textures, colors, and details are clear.
	                     - Follow the typical visual style of top e-commerce websites like Amazon, Flipkart, or Shopify.
	                     - Make the product appear life-like and professionally photographed in a studio setup.
	                     - The final image should look immediately ready for use on an e-commerce website without further editing.
	                     """, category, name, description);

	        byte[] aiImage = aiImageGenService.generateImage(imagePrompt);

	        return aiImage;
	    }
}
