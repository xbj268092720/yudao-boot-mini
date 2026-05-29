package io.rong.imlib.navigation;

import io.rong.imlib.navigation.NavigationClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class BaseNavigationClient {
    private List<NavigationObserver> navigationObservers = new ArrayList();
    private NavigationClient.NaviUpdateListener naviUpdateListener = null;

    public void addObserver(NavigationObserver observer) {
        if (observer == null || this.navigationObservers.contains(observer)) {
            return;
        }
        this.navigationObservers.add(observer);
    }

    public void removeObserver(NavigationObserver observer) {
        this.navigationObservers.remove(observer);
    }

    @Deprecated
    public void onNaviSuccess(String userId) {
        Iterator it = new ArrayList(this.navigationObservers).iterator();
        while (it.hasNext()) {
            NavigationObserver navigationObserver = (NavigationObserver) it.next();
            if (navigationObserver != null) {
                navigationObserver.onSuccess(userId);
            }
        }
    }

    public void onNaviSuccess(String userId, String reason) {
        Iterator it = new ArrayList(this.navigationObservers).iterator();
        while (it.hasNext()) {
            NavigationObserver navigationObserver = (NavigationObserver) it.next();
            if (navigationObserver != null) {
                navigationObserver.onSuccess(userId, reason);
            }
        }
    }

    public void onNaviUpdate(String reason) {
        Iterator it = new ArrayList(this.navigationObservers).iterator();
        while (it.hasNext()) {
            NavigationObserver navigationObserver = (NavigationObserver) it.next();
            if (navigationObserver != null) {
                navigationObserver.onUpdate(reason);
            }
        }
    }

    public void onNaviError(String userId, int errorCode) {
        Iterator it = new ArrayList(this.navigationObservers).iterator();
        while (it.hasNext()) {
            NavigationObserver navigationObserver = (NavigationObserver) it.next();
            if (navigationObserver != null) {
                navigationObserver.onError(userId, errorCode);
            }
        }
    }

    public void setNaviUpdateListener(NavigationClient.NaviUpdateListener listener) {
        this.naviUpdateListener = listener;
    }

    public void notifyNaviUpdate() {
        NavigationClient.NaviUpdateListener naviUpdateListener = this.naviUpdateListener;
        if (naviUpdateListener != null) {
            naviUpdateListener.onNaviUpdate();
        }
    }
}
