package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline feline;

    @Test
    public void getKittensReturnsCountFromFeline() throws Exception {
        Mockito.when(feline.getKittens()).thenReturn(1);
        Lion lion = new Lion("Самец", feline);
        int actualKittens = lion.getKittens();
        Assert.assertEquals(1, actualKittens);
        Mockito.verify(feline).getKittens();
    }

    @Test
    public void getFoodReturnsFoodFromFeline() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.eatMeat()).thenReturn(expectedFood);
        Lion lion = new Lion("Самец", feline);
        List<String> actualFood = lion.getFood();
        Assert.assertEquals(expectedFood, actualFood);
        Mockito.verify(feline).eatMeat();
    }

    @Test(expected = Exception.class)
    public void constructorWithUnknownSexThrowsException() throws Exception {
        new Lion("Неизвестный пол", feline);
    }
}
