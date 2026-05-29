package io.rong.imlib.navigation;

/* loaded from: classes3.dex */
public class LocationConfig {
    private boolean configure;
    private int[] conversationTypes;
    private int distanceFilter;
    private int maxParticipant;
    private int refreshInterval;

    public boolean isConfigure() {
        return this.configure;
    }

    public void setConfigure(boolean configure) {
        this.configure = configure;
    }

    public int[] getConversationTypes() {
        return this.conversationTypes;
    }

    public void setConversationTypes(int[] conversationTypes) {
        this.conversationTypes = conversationTypes;
    }

    int getMaxParticipant() {
        return this.maxParticipant;
    }

    void setMaxParticipant(int maxParticipant) {
        this.maxParticipant = maxParticipant;
    }

    public int getRefreshInterval() {
        return this.refreshInterval;
    }

    void setRefreshInterval(int refreshInterval) {
        this.refreshInterval = refreshInterval;
    }

    public int getDistanceFilter() {
        return this.distanceFilter;
    }

    void setDistanceFilter(int distanceFilter) {
        this.distanceFilter = distanceFilter;
    }
}
