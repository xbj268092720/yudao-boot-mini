package com.ypx.imagepicker.helper.launcher;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes2.dex */
public class PLauncher {
    private static final String TAG = "PLauncher";
    private Context mContext;
    private PRouter mRouterFragment;
    private PRouterV4 mRouterFragmentV4;

    public interface Callback {
        void onActivityResult(int i, Intent intent);
    }

    public static PLauncher init(Fragment fragment) {
        return init(fragment.getActivity());
    }

    public static PLauncher init(FragmentActivity fragmentActivity) {
        return new PLauncher(fragmentActivity);
    }

    public static PLauncher init(Activity activity) {
        return new PLauncher(activity);
    }

    private PLauncher(FragmentActivity fragmentActivity) {
        this.mContext = fragmentActivity;
        this.mRouterFragmentV4 = getRouterFragmentV4(fragmentActivity);
    }

    private PLauncher(Activity activity) {
        this.mContext = activity;
        this.mRouterFragment = getRouterFragment(activity);
    }

    private PRouterV4 getRouterFragmentV4(FragmentActivity fragmentActivity) {
        PRouterV4 pRouterV4FindRouterFragmentV4 = findRouterFragmentV4(fragmentActivity);
        if (pRouterV4FindRouterFragmentV4 != null) {
            return pRouterV4FindRouterFragmentV4;
        }
        PRouterV4 pRouterV4NewInstance = PRouterV4.newInstance();
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        supportFragmentManager.beginTransaction().add(pRouterV4NewInstance, TAG).commitAllowingStateLoss();
        supportFragmentManager.executePendingTransactions();
        return pRouterV4NewInstance;
    }

    private PRouterV4 findRouterFragmentV4(FragmentActivity fragmentActivity) {
        return (PRouterV4) fragmentActivity.getSupportFragmentManager().findFragmentByTag(TAG);
    }

    private PRouter getRouterFragment(Activity activity) {
        PRouter pRouterFindRouterFragment = findRouterFragment(activity);
        if (pRouterFindRouterFragment != null) {
            return pRouterFindRouterFragment;
        }
        PRouter pRouterNewInstance = PRouter.newInstance();
        android.app.FragmentManager fragmentManager = activity.getFragmentManager();
        fragmentManager.beginTransaction().add(pRouterNewInstance, TAG).commitAllowingStateLoss();
        fragmentManager.executePendingTransactions();
        return pRouterNewInstance;
    }

    private PRouter findRouterFragment(Activity activity) {
        return (PRouter) activity.getFragmentManager().findFragmentByTag(TAG);
    }

    public void startActivityForResult(Class<?> cls, Callback callback) {
        startActivityForResult(new Intent(this.mContext, cls), callback);
    }

    public void startActivityForResult(Intent intent, Callback callback) {
        PRouterV4 pRouterV4 = this.mRouterFragmentV4;
        if (pRouterV4 != null) {
            pRouterV4.startActivityForResult(intent, callback);
            return;
        }
        PRouter pRouter = this.mRouterFragment;
        if (pRouter != null) {
            pRouter.startActivityForResult(intent, callback);
            return;
        }
        throw new RuntimeException("please do init first!");
    }
}
