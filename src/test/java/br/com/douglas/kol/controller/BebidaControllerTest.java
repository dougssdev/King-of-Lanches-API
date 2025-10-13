package br.com.douglas.kol.controller;

import br.com.douglas.kol.dto.bebida.DadosAtualizacaoBebida;
import br.com.douglas.kol.dto.bebida.DadosCadastroBebida;
import br.com.douglas.kol.dto.bebida.DadosDetalhamentoBebida;
import br.com.douglas.kol.dto.bebida.DadosListagemBebida;
import br.com.douglas.kol.service.BebidaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Slf4j
@WebMvcTest(BebidaController.class)
class BebidaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BebidaService service;

    @Test
    @DisplayName("Given bebida register dto When adiciona bebida Then return bebida detail dto")
    void testGiven_BebidaRegisterDTO_When_AdicionaBebida_Then_ReturnBebidaDetailDTOAndStatusCreated() throws Exception {
        //Given

        DadosCadastroBebida data = new DadosCadastroBebida("Sprite", new BigDecimal(6), 100);
        DadosDetalhamentoBebida detail = new DadosDetalhamentoBebida(1L, "Sprite", new BigDecimal(6), 100);

        given(service.salvar(data)).willReturn(detail);

        //When

        ResultActions actions = mockMvc.perform(post("/bebidas/adicionar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(data)));


        //Then

        actions.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome", is("Sprite")))
                .andExpect(jsonPath("$.quantidade", is(100)));
    }

    @Test
    @DisplayName("Given Empty Bebida Register DTO When Adicionar Bebida Then Return Bad Request")
    void testGiven_EmptyBebidaRegisterDto_When_AdicionarBebida_Then_ReturnBadRequestHttpCode() throws Exception {
        //Given

        DadosCadastroBebida data = new DadosCadastroBebida("Sprite", new BigDecimal(6), 100);

        given(service.salvar(data)).willReturn(null);

        //When

        ResultActions actions = mockMvc.perform(post("/bebidas/adicionar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(data)));

        //Then

        actions.andDo(print())
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Given Pageable When Listar Bebidas Then Return Ok Http Code")
    void testGiven_Pageable_When_ListarBebidas_Then_ReturnOkHttpCode() throws Exception {

        //Given

        Pageable pageable = PageRequest.of(0, 2);

        DadosListagemBebida bebida0 = new DadosListagemBebida(1L, "Sprite", new BigDecimal(6), 100);
        DadosListagemBebida bebida1 = new DadosListagemBebida(1L, "Coca-cola", new BigDecimal(6), 100);

        Page<DadosListagemBebida> page = new PageImpl<>(List.of(bebida0, bebida1));

        given(service.listar(pageable)).willReturn(page);

        //When && Then

        mockMvc.perform(get("/bebidas/listar"))
                .andExpect(status().isOk())
                .andDo(print());

    }

    @Test
    @DisplayName("Given Bebida Update When Atualiza Bebida Then Return Ok Http Code")
    void testGiven_BebidaUpdateDate_When_AtualizaBebida_Then_ReturnOkHttpCode() throws Exception {

        //Given
        DadosAtualizacaoBebida updateData =
                new DadosAtualizacaoBebida(1L, "Coca-cola", new BigDecimal(6), 100);

        DadosDetalhamentoBebida detail = new DadosDetalhamentoBebida(1L, "Sprite", new BigDecimal(8), 100);

        given(service.atualizar(updateData)).willReturn(detail);

        //When

        ResultActions actions = mockMvc.perform(put("/bebidas/atualizar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateData)));

        //Then

        actions.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome", is("Sprite")))
                .andExpect(jsonPath("$.preco", is(8)));

    }

    @Test
    @DisplayName("Given Bebida Long Id When Excluir Then Return No Content Http Code")
    void testGiven_BebidaLongId_When_Excluir_Then_ReturnNoContentHttpCode() throws Exception {

        //Given

        Long id = 1L;

        willDoNothing().given(service).excluir(id);

        //When && Then

        mockMvc.perform(delete("/bebidas/{id}", id))
                .andExpect(status().isNoContent());


    }
}