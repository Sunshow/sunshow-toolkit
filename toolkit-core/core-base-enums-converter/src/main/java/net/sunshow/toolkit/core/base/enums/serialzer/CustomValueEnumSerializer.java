package net.sunshow.toolkit.core.base.enums.serialzer;

import org.apache.commons.beanutils.BeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

/**
 * 自定义enum使用value序列化
 *
 * @author sunshow
 */
public class CustomValueEnumSerializer<T> extends ValueSerializer<T> {

    protected final transient Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void serialize(T value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
        try {
            gen.writeNumber(Integer.parseInt(BeanUtils.getProperty(value, "value")));
        } catch (Exception e) {
            logger.error("自定义enum序列化出错, value={}", value);
            logger.error(e.getMessage(), e);
        }
    }
}
