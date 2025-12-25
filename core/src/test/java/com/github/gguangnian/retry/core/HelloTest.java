package com.github.gguangnian.retry.core;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 */
public class HelloTest {

    private static final Logger logger = LoggerFactory.getLogger(HelloTest.class);

    @Test
    public void testSayHello() {
        logger.debug("Hello World !");
        logger.info("Hello World !");
        logger.warn("Hello World !");
        logger.error("Hello World !");
    }
}
