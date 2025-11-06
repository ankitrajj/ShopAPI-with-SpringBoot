package in.ankit.services;

import com.fasterxml.jackson.core.JsonProcessingException;

import in.ankit.responses.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductRegisServiceImpl implements ProductRedisService {@Override
	public void clear() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ProductResponse> getAllProducts(String keyword, Long categoryId, PageRequest pageRequest,
			String sortField, String sortDirection) throws JsonProcessingException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void saveAllProducts(List<ProductResponse> productResponses, String keyword, Long categoryId,
			PageRequest pageRequest, String sortField, String sortDirection) throws JsonProcessingException {
		// TODO Auto-generated method stub
		
	}

   
}
