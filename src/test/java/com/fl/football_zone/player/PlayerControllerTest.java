package com.fl.football_zone.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class PlayerControllerTest {

    private PlayerController playerController;

    @Mock
    private PlayerService playerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        playerController = new PlayerController(playerService);
    }

    @Test
    void getPlayers_returnsPlayers_whenNoParamsProvided() {
        // Arrange
        List<Player> players = List.of(new Player());
        when(playerService.getPlayers()).thenReturn(players);

        // Act
        List<Player> result = playerController.getPlayers(null, null, null, null);

        // Assert
        assertEquals(1, result.size(), "Should return players from service when no params provided");
    }

    @Test
    void getPlayers_returnsPlayersByTeam_whenTeamParamProvided() {
        // Arrange
        List<Player> players = List.of(new Player());
        when(playerService.getPlayersFromTeam("Arsenal")).thenReturn(players);

        // Act
        List<Player> result = playerController.getPlayers("Arsenal", null, null, null);

        // Assert
        assertEquals(1, result.size(), "Should return players from team when team param provided");
    }
}
