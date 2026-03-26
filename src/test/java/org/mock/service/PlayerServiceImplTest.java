package org.mock.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mock.DataProvider;
import org.mock.persistence.entity.Player;
import org.mock.persistence.entity.repository.PlayerRepositoryImpl;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceImplTest {
    @Mock
    private PlayerRepositoryImpl playerRepository;
    @InjectMocks
    private PlayerServiceImpl playerService;

//    @BeforeEach
//    void init(){
//        MockitoAnnotations.openMocks(this);
//    }

//    @BeforeEach
//    public void init(){
//        PlayerRepositoryImpl playerRepository = mock(PlayerRepositoryImpl.class);
//        this.playerService = new PlayerServiceImpl(playerRepository);
//    }

    @Test
    public void testFindAll(){

        // When
        when(this. playerRepository.findAll()).thenReturn(DataProvider.playerListMock());
        List<Player> result = playerService.findAll();

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals("Lionel Messi",result.get(0).getName());
        assertEquals("Inter Miami",result.get(0).getTeam());
        assertEquals("Delantero",result.get(0).getPosition());
    }

    @Test
    public void testFindById(){
        // Given
        Long id = 1L;

        // When
        when(this.playerRepository.findById(anyLong())).thenReturn(DataProvider.playerMock());
        Player player = this.playerService.findById(id);

        // Then
        assertEquals("Lionel Messi",player.getName());
        assertEquals("Inter Miami",player.getTeam());
        assertEquals("Delantero",player.getPosition());
        verify(this.playerRepository, times(1)).findById(anyLong());
    }

    @Test
    public void testSave(){
        // Given
        Player player = DataProvider.newPlayerMock();

        // When
        this.playerService.save(player);

        // Then
        ArgumentCaptor<Player> playerArgumentCaptor = ArgumentCaptor.forClass(Player.class);
        verify(this.playerRepository).save(playerArgumentCaptor.capture());
        assertEquals("Luiz Diaz", playerArgumentCaptor.getValue().getName());
    }

    @Test
    void testDeleteById(){
        // Given
        Long id = 1L;

        // When
        this.playerService.deleteById(id);

        // Then
        ArgumentCaptor<Long> longArgumentCaptor = ArgumentCaptor.forClass(Long.class);
        verify(this.playerRepository).deleteById(anyLong());
        verify(this.playerRepository).deleteById(longArgumentCaptor.capture());
        assertEquals(1L, longArgumentCaptor.getValue());
    }
}
