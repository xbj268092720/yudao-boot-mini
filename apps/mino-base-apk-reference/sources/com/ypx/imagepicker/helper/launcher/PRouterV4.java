package com.ypx.imagepicker.helper.launcher;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import com.ypx.imagepicker.helper.launcher.PLauncher;
import java.util.Random;

/* loaded from: classes2.dex */
public class PRouterV4 extends Fragment {
    private SparseArray<PLauncher.Callback> mCallbacks = new SparseArray<>();
    private Random mCodeGenerator = new Random();

    public static PRouterV4 newInstance() {
        return new PRouterV4();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    public void startActivityForResult(Intent intent, PLauncher.Callback callback) {
        int iMakeRequestCode = makeRequestCode();
        this.mCallbacks.put(iMakeRequestCode, callback);
        startActivityForResult(intent, iMakeRequestCode);
    }

    private int makeRequestCode() {
        int iNextInt;
        int i = 0;
        do {
            iNextInt = this.mCodeGenerator.nextInt(65535);
            i++;
            if (this.mCallbacks.indexOfKey(iNextInt) < 0) {
                break;
            }
        } while (i < 10);
        return iNextInt;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        PLauncher.Callback callback = this.mCallbacks.get(i);
        this.mCallbacks.remove(i);
        if (callback != null) {
            callback.onActivityResult(i2, intent);
        }
    }
}
