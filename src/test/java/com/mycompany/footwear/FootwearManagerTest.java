
package com.mycompany.footwear;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FootwearManagerTest {

    @BeforeEach
    public void setUp() {
        FootwearManager.getInventory().clear();
    }

    @Test
    public void testAddFootwear() {
        Sneakers sneaker = new Sneakers("S1", "Nike", 1200.00, 10, "Sport");
        FootwearManager.getInventory().add(sneaker);
        assertEquals(1, FootwearManager.getInventory().size());
    }

    @Test
    public void testSearchFootwear() {
        Sneakers sneaker = new Sneakers("S2", "Adidas", 1500.00, 5, "Casual");
        FootwearManager.getInventory().add(sneaker);

        Footwear found = FootwearManager.searchFootwear("S2");
        assertNotNull(found);
        assertEquals("Adidas", found.getBrand());
    }

    @Test
    public void testDeleteFootwear() {
        Boots boot = new Boots("B1", "Timberland", 2500.00, 3, true);
        FootwearManager.getInventory().add(boot);

        assertEquals(1, FootwearManager.getInventory().size());
        FootwearManager.getInventory().remove(boot);
        assertEquals(0, FootwearManager.getInventory().size());
    }
}
