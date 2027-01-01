package thaumcraft.platform.config;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

/** Lightweight validated properties configuration used by the Fabric port. */
public final class FabricConfig {
    private final String fileName;
    private final Map<String, Value<?>> values = new LinkedHashMap<>();

    public FabricConfig(String fileName) {
        this.fileName = fileName;
    }

    public BooleanValue bool(String key, boolean defaultValue) {
        BooleanValue value = new BooleanValue(key, defaultValue);
        this.values.put(key, value);
        return value;
    }

    public IntValue integer(String key, int defaultValue, int min, int max) {
        IntValue value = new IntValue(key, defaultValue, min, max);
        this.values.put(key, value);
        return value;
    }

    public void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(this.fileName);
        Properties properties = new Properties();
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                properties.load(reader);
            } catch (IOException exception) {
                throw new IllegalStateException("Unable to read config " + path, exception);
            }
        }
        for (Value<?> value : this.values.values()) {
            value.read(properties);
        }
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                properties.store(writer, "Thaumcraft configuration. Values outside their allowed range use the default.");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to write config " + path, exception);
        }
    }

    public abstract static class Value<T> {
        protected final String key;
        protected final T defaultValue;
        protected T value;

        protected Value(String key, T defaultValue) {
            this.key = key;
            this.defaultValue = defaultValue;
            this.value = defaultValue;
        }

        abstract void read(Properties properties);

        public T getDefault() {
            return this.defaultValue;
        }

        public T get() {
            return this.value;
        }
    }

    public static final class BooleanValue extends Value<Boolean> {
        private BooleanValue(String key, boolean defaultValue) {
            super(key, defaultValue);
        }

        @Override
        void read(Properties properties) {
            String raw = properties.getProperty(this.key);
            if (raw == null) {
                properties.setProperty(this.key, Boolean.toString(this.defaultValue));
                return;
            }
            if ("true".equalsIgnoreCase(raw) || "false".equalsIgnoreCase(raw)) {
                this.value = Boolean.parseBoolean(raw);
            } else {
                properties.setProperty(this.key, Boolean.toString(this.defaultValue));
            }
        }

        public boolean getAsBoolean() {
            return this.value;
        }
    }

    public static final class IntValue extends Value<Integer> {
        private final int min;
        private final int max;

        private IntValue(String key, int defaultValue, int min, int max) {
            super(key, defaultValue);
            this.min = min;
            this.max = max;
        }

        @Override
        void read(Properties properties) {
            String raw = properties.getProperty(this.key);
            if (raw == null) {
                properties.setProperty(this.key, Integer.toString(this.defaultValue));
                return;
            }
            try {
                int parsed = Integer.parseInt(raw.trim());
                if (parsed < this.min || parsed > this.max) {
                    properties.setProperty(this.key, Integer.toString(this.defaultValue));
                } else {
                    this.value = parsed;
                }
            } catch (NumberFormatException exception) {
                properties.setProperty(this.key, Integer.toString(this.defaultValue));
            }
        }

        public int getAsInt() {
            return this.value;
        }
    }
}
