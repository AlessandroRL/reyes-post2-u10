package com.taller.productos.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.taller.productos.domain.Producto;
import com.taller.productos.repository.ProductoRepository;
import com.taller.productos.web.ProductoRequest;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    @Test
    void buscarCuandoNoExisteLanzaExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.buscar(99L))
                .isInstanceOf(NoSuchElementException.class)
                .hasMessage("Producto no encontrado: 99");
    }

    @Test
    void buscarCuandoExisteRetornaProducto() {
        Producto producto = new Producto(1L, "Teclado", 50.0, 10);
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Producto resultado = productoService.buscar(1L);

        assertThat(resultado.getNombre()).isEqualTo("Teclado");
    }

    @Test
    void crearTrimeaNombreYSoloGuardaProductoValido() {
        ProductoRequest request = new ProductoRequest("  Monitor  ", 200.0, 4);
        when(productoRepository.save(any(Producto.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Producto producto = productoService.crear(request);

        assertThat(producto.getNombre()).isEqualTo("Monitor");
        verify(productoRepository).save(any(Producto.class));
    }

    @Test
    void procesarProductoRechazaNombreVacio() {
        assertThatThrownBy(() -> productoService.procesarProducto("   ", 10.0, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El nombre no puede estar vacío");
    }

    @Test
    void actualizarGuardaLosNuevosDatos() {
        Producto existente = new Producto(5L, "Mouse", 25.0, 3);
        ProductoRequest request = new ProductoRequest("Mouse gamer", 45.0, 6);
        when(productoRepository.findById(5L)).thenReturn(Optional.of(existente));
        when(productoRepository.save(any(Producto.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Producto actualizado = productoService.actualizar(5L, request);

        assertThat(actualizado.getNombre()).isEqualTo("Mouse gamer");
        assertThat(actualizado.getPrecio()).isEqualTo(45.0);
        assertThat(actualizado.getStock()).isEqualTo(6);
    }

    @Test
    void listarDelegatesToRepository() {
        when(productoRepository.findAll()).thenReturn(List.of(new Producto(2L, "Cable", 5.0, 20)));

        List<Producto> productos = productoService.listar();

        assertThat(productos).hasSize(1);
    }
}
