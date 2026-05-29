package io.rong.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class CollectionUtils {
    private CollectionUtils() {
    }

    public static <T> boolean containsNull(Collection<T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return true;
            }
        }
        return false;
    }

    public static <T> boolean checkNullOrContainsNull(Collection<T> collection) {
        if (collection == null) {
            return true;
        }
        return containsNull(collection);
    }

    public static <T> boolean checkNullOrEmptyOrContainsNull(Collection<T> collection) {
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        return containsNull(collection);
    }

    public static <T> List<T> getAndDeduplicate(List<T> list) {
        if (list == null) {
            return new ArrayList();
        }
        return new ArrayList(new HashSet(list));
    }
}
