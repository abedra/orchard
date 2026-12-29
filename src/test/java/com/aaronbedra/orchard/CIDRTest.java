package com.aaronbedra.orchard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CIDRTest {
    @Test
    public void testIPv4InDefaultRoute() throws OrchardException {
        assertTrue(CIDR.valueOf("0.0.0.0/0").contains("1.42.1.42"));
    }

    @Test
    public void testIPv4InBlock() throws OrchardException {
        assertTrue(CIDR.valueOf("1.1.1.0/1").contains("0.0.0.0"));
        assertTrue(CIDR.valueOf("1.1.1.0/1").contains("127.255.255.255"));
    }

    @Test
    public void testIPv4NotInBlock() throws OrchardException {
        assertFalse(CIDR.valueOf("1.1.1.0/24").contains("1.1.2.15"));
    }

    @Test
    public void testIPv6InBlock() throws OrchardException {
        assertTrue(CIDR.valueOf("1fff:0:0a88:85a3:0:0:ac1f:8001/24")
                .contains("1fff:0:0a88:85a3:0:0:ac1f:8002"));
    }

    @Test
    public void testIPv6NotInBlock() throws OrchardException {
        assertFalse(CIDR.valueOf("1fff:0:0a88:85a3:0:0:ac1f:8001/128")
                .contains("1fff:0:0a88:85a3:0:0:ac1f:8002"));
    }

    @Test
    public void testNullAddress() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1.1.1.0/24").contains(null));
    }

    @Test
    public void testNullCIDR() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf(null).contains("1.1.1.15"));
    }

    @Test
    public void testCIDRWithNoMask() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1.1.1.0").contains("1.1.1.15"));
    }

    @Test
    public void testCIDRWithNaNMask() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1.1.1.0/foo").contains("1.1.1.15"));
    }

    @Test
    public void testIPv4CIDRWithNegativeMask() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1.1.1.0/-8").contains("1.1.1.15"));
    }

    @Test
    public void testIPv4CIDRWithHighMask() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1.1.1.0/33").contains("1.1.1.15"));
    }

    @Test
    public void testIPv4CIDRCanGetMask() throws OrchardException {
        assertEquals(32, CIDR.valueOf("1.1.1.0/32").getMask());
        assertEquals(0, CIDR.valueOf("1.1.1.0/0").getMask());
    }
    
    @Test
    public void testIPv4CIDRCanGetAddress() throws OrchardException {
        assertEquals("1.1.1.0", CIDR.valueOf("1.1.1.0/32").getAddress().getHostAddress());
    }

    @Test
    public void testIPv6CIDRWithLowMask() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1fff:0:0a88:85a3:0:0:ac1f:8001/0")
                .contains("1fff:0:0a88:85a3:0:0:ac1f:8002"));
    }

    @Test
    public void testIPv6CIDRWithHighMask() {
        assertThrows(OrchardException.class, () -> CIDR.valueOf("1fff:0:0a88:85a3:0:0:ac1f:8001/129")
                .contains("1fff:0:0a88:85a3:0:0:ac1f:8002"));
    }

    @Test
    public void testIPv6CIDRCanGetMask() throws OrchardException {
        assertEquals(128, CIDR.valueOf("1fff:0:0a88:85a3:0:0:ac1f:8001/128").getMask());
        assertEquals(8, CIDR.valueOf("1fff:0:0a88:85a3:0:0:ac1f:8001/8").getMask());
    }

    @Test
    public void testIPv6CIDRCanGetAddress() throws OrchardException {
        assertEquals("1fff:0:a88:85a3:0:0:ac1f:8001", CIDR.valueOf("1fff:0:a88:85a3:0:0:ac1f:8001/128").getAddress().getHostAddress());
    }

    @Test
    public void testCIDR4toString() throws OrchardException {
        assertEquals("1.1.1.0/24", CIDR.valueOf("1.1.1.0/24").toString());
    }

    @Test
    public void testCIDR6toString() throws OrchardException {
        assertEquals("1fff:0:a88:85a3:0:0:ac1f:8001/128", CIDR.valueOf("1fff:0:a88:85a3:0:0:ac1f:8001/128").toString());
    }
}
