package com.sir.integration_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TransformationService {
    private static final Logger logger = LoggerFactory.getLogger(TransformationService.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final XmlMapper xmlMapper = new XmlMapper();

    public void process(String json) throws Exception {
        logger.info("🔄 TRANSFORMATION START - Converting JSON to XML");

        // JSON → Object
        Object obj = objectMapper.readValue(json, Object.class);
        logger.info("📋 JSON parsed successfully: {}", obj.getClass().getSimpleName());

        // Object → XML
        String xml = xmlMapper.writeValueAsString(obj);
        logger.info("📄 XML generated: {}", xml);

        // Route to next system
        route(xml);
    }

    private void route(String xml) {
        logger.info("🚀 ROUTING TO NOTIFICATION SERVICE");
        logger.info("📦 XML Payload: {}", xml);

        // Later → call REST API or MQ
        logger.info("✅ ROUTING COMPLETED - Ready to send to notification service");
    }
}
