package io.rong.imlib.model;

/* loaded from: classes3.dex */
public class HardwareResource {
    private ResourceType mResourceType;

    public ResourceType getmResourceType() {
        return this.mResourceType;
    }

    public void setmResourceType(ResourceType mResourceType) {
        this.mResourceType = mResourceType;
    }

    public enum ResourceType {
        AUDIO(1),
        VIDEO(2);

        private int value;

        ResourceType(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static ResourceType valueOf(int value) {
            for (ResourceType resourceType : values()) {
                if (resourceType.value == value) {
                    return resourceType;
                }
            }
            return null;
        }
    }
}
