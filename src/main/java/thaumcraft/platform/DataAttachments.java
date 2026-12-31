package thaumcraft.platform;

import java.util.function.Consumer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import thaumcraft.Thaumcraft;

public final class DataAttachments {
    private DataAttachments() {
    }

    static <T> AttachmentType<T> register(String name, Consumer<AttachmentRegistry.Builder<T>> factory) {
        return AttachmentRegistry.create(Thaumcraft.id(name), factory);
    }
}
