package com.store.infrastructure.adapter.in.rest;

import com.store.domain.port.in.ProductUseCase;
import com.store.infrastructure.adapter.in.rest.dto.request.CreateProductRequest;
import com.store.infrastructure.adapter.in.rest.dto.response.ProductResponse;
import com.store.infrastructure.adapter.in.rest.mapper.ProductDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Gestion del catalogo")
public class ProductController {

    private final ProductUseCase productUseCase;
    private final ProductDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear producto")
    public ProductResponse create(@Valid @RequestBody CreateProductRequest request) {
        return mapper.toResponse(productUseCase.create(mapper.toDomain(request)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por id")
    public ProductResponse findById(@PathVariable Long id) {
        return mapper.toResponse(productUseCase.findById(id));
    }

    @GetMapping
    @Operation(summary = "Listar productos con filtros")
    public List<ProductResponse> findAll(@RequestParam(required = false) String size,
                                         @RequestParam(required = false) String color,
                                         @RequestParam(required = false) String category) {
        return productUseCase.findAll(size, color, category).stream().map(mapper::toResponse).toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto")
    public ProductResponse update(@PathVariable Long id, @Valid @RequestBody CreateProductRequest request) {
        return mapper.toResponse(productUseCase.update(id, mapper.toDomain(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar producto")
    public void delete(@PathVariable Long id) {
        productUseCase.delete(id);
    }
}

