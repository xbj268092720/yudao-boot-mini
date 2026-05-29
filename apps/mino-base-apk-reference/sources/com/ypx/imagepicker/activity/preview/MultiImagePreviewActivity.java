package com.ypx.imagepicker.activity.preview;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ypx.imagepicker.ImagePicker;
import com.ypx.imagepicker.R;
import com.ypx.imagepicker.activity.PickerActivityManager;
import com.ypx.imagepicker.activity.multi.MultiImagePickerActivity;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.bean.ImageSet;
import com.ypx.imagepicker.bean.selectconfig.MultiSelectConfig;
import com.ypx.imagepicker.data.MediaItemsDataSource;
import com.ypx.imagepicker.data.ProgressSceneEnum;
import com.ypx.imagepicker.helper.launcher.PLauncher;
import com.ypx.imagepicker.presenter.IPickerPresenter;
import com.ypx.imagepicker.utils.PViewSizeUtils;
import com.ypx.imagepicker.views.PickerUiConfig;
import com.ypx.imagepicker.views.base.PreviewControllerView;
import com.ypx.imagepicker.views.wx.WXPreviewControllerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class MultiImagePreviewActivity extends FragmentActivity implements MediaItemsDataSource.MediaItemProvider {
    public static final String INTENT_KEY_SELECT_LIST = "selectList";
    static ImageSet currentImageSet;
    private WeakReference<Activity> activityWeakReference;
    private PreviewControllerView controllerView;
    private DialogInterface dialogInterface;
    private int mCurrentItemPosition = 0;
    private ArrayList<ImageItem> mImageList;
    private ArrayList<ImageItem> mSelectList;
    private ViewPager mViewPager;
    private IPickerPresenter presenter;
    private MultiSelectConfig selectConfig;
    private PickerUiConfig uiConfig;

    public interface PreviewResult {
        void onResult(ArrayList<ImageItem> arrayList, boolean z);
    }

    public static void intent(Activity activity, ImageSet imageSet, ArrayList<ImageItem> arrayList, MultiSelectConfig multiSelectConfig, IPickerPresenter iPickerPresenter, int i, final PreviewResult previewResult) {
        if (activity == null || arrayList == null || multiSelectConfig == null || iPickerPresenter == null || previewResult == null) {
            return;
        }
        if (imageSet != null) {
            currentImageSet = imageSet.copy();
        }
        Intent intent = new Intent(activity, (Class<?>) MultiImagePreviewActivity.class);
        intent.putExtra(INTENT_KEY_SELECT_LIST, arrayList);
        intent.putExtra(MultiImagePickerActivity.INTENT_KEY_SELECT_CONFIG, multiSelectConfig);
        intent.putExtra(MultiImagePickerActivity.INTENT_KEY_PRESENTER, iPickerPresenter);
        intent.putExtra(MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX, i);
        PLauncher.init(activity).startActivityForResult(intent, new PLauncher.Callback() { // from class: com.ypx.imagepicker.activity.preview.MultiImagePreviewActivity.1
            @Override // com.ypx.imagepicker.helper.launcher.PLauncher.Callback
            public void onActivityResult(int i2, Intent intent2) {
                ArrayList<ImageItem> arrayList2;
                if (intent2 == null || !intent2.hasExtra(ImagePicker.INTENT_KEY_PICKER_RESULT) || (arrayList2 = (ArrayList) intent2.getSerializableExtra(ImagePicker.INTENT_KEY_PICKER_RESULT)) == null) {
                    return;
                }
                previewResult.onResult(arrayList2, i2 == 0);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.activityWeakReference = new WeakReference<>(this);
        if (isIntentDataFailed()) {
            finish();
            return;
        }
        PickerActivityManager.addActivity(this);
        setContentView(R.layout.picker_activity_preview);
        setUI();
        loadMediaPreviewList();
    }

    private boolean isIntentDataFailed() {
        if (getIntent() != null && getIntent().hasExtra(MultiImagePickerActivity.INTENT_KEY_SELECT_CONFIG) && getIntent().hasExtra(MultiImagePickerActivity.INTENT_KEY_PRESENTER)) {
            this.selectConfig = (MultiSelectConfig) getIntent().getSerializableExtra(MultiImagePickerActivity.INTENT_KEY_SELECT_CONFIG);
            this.presenter = (IPickerPresenter) getIntent().getSerializableExtra(MultiImagePickerActivity.INTENT_KEY_PRESENTER);
            this.mCurrentItemPosition = getIntent().getIntExtra(MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX, 0);
            ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra(INTENT_KEY_SELECT_LIST);
            if (arrayList != null && this.presenter != null) {
                this.mSelectList = new ArrayList<>(arrayList);
                this.uiConfig = this.presenter.getUiConfig(this.activityWeakReference.get());
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCallBack(boolean z) {
        Intent intent = new Intent();
        intent.putExtra(ImagePicker.INTENT_KEY_PICKER_RESULT, this.mSelectList);
        setResult(z ? ImagePicker.REQ_PICKER_RESULT_CODE : 0, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        notifyCallBack(false);
    }

    private void loadMediaPreviewList() throws Resources.NotFoundException {
        ImageSet imageSet = currentImageSet;
        if (imageSet == null) {
            initViewPager(this.mSelectList);
            return;
        }
        if (imageSet.imageItems != null && currentImageSet.imageItems.size() > 0 && currentImageSet.imageItems.size() >= currentImageSet.count) {
            initViewPager(currentImageSet.imageItems);
        } else {
            this.dialogInterface = getPresenter().showProgressDialog(this, ProgressSceneEnum.loadMediaItem);
            ImagePicker.provideMediaItemsFromSet(this, currentImageSet, this.selectConfig.getMimeTypes(), this);
        }
    }

    @Override // com.ypx.imagepicker.data.MediaItemsDataSource.MediaItemProvider
    public void providerMediaItems(ArrayList<ImageItem> arrayList, ImageSet imageSet) throws Resources.NotFoundException {
        DialogInterface dialogInterface = this.dialogInterface;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        initViewPager(arrayList);
    }

    private ArrayList<ImageItem> filterVideo(ArrayList<ImageItem> arrayList) {
        if (this.selectConfig.isCanPreviewVideo()) {
            ArrayList<ImageItem> arrayList2 = new ArrayList<>(arrayList);
            this.mImageList = arrayList2;
            return arrayList2;
        }
        this.mImageList = new ArrayList<>();
        Iterator<ImageItem> it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            ImageItem next = it.next();
            if (next.isVideo() || next.isGif()) {
                i2++;
            } else {
                this.mImageList.add(next);
            }
            if (i3 == this.mCurrentItemPosition) {
                i = i3 - i2;
            }
            i3++;
        }
        this.mCurrentItemPosition = i;
        return this.mImageList;
    }

    private void setUI() {
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewpager);
        this.mViewPager = viewPager;
        viewPager.setBackgroundColor(this.uiConfig.getPreviewBackgroundColor());
        PreviewControllerView previewControllerView = this.uiConfig.getPickerUiProvider().getPreviewControllerView(this.activityWeakReference.get());
        this.controllerView = previewControllerView;
        if (previewControllerView == null) {
            this.controllerView = new WXPreviewControllerView(this);
        }
        this.controllerView.setStatusBar();
        this.controllerView.initData(this.selectConfig, this.presenter, this.uiConfig, this.mSelectList);
        if (this.controllerView.getCompleteView() != null) {
            this.controllerView.getCompleteView().setOnClickListener(new View.OnClickListener() { // from class: com.ypx.imagepicker.activity.preview.MultiImagePreviewActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (PViewSizeUtils.onDoubleClick()) {
                        return;
                    }
                    MultiImagePreviewActivity.this.notifyCallBack(true);
                }
            });
        }
        ((FrameLayout) findViewById(R.id.mPreviewPanel)).addView(this.controllerView, new FrameLayout.LayoutParams(-1, -1));
    }

    private void initViewPager(ArrayList<ImageItem> arrayList) throws Resources.NotFoundException {
        ArrayList<ImageItem> arrayListFilterVideo = filterVideo(arrayList);
        this.mImageList = arrayListFilterVideo;
        if (arrayListFilterVideo == null || arrayListFilterVideo.size() == 0) {
            getPresenter().tip(this, getString(R.string.picker_str_preview_empty));
            finish();
            return;
        }
        if (this.mCurrentItemPosition < 0) {
            this.mCurrentItemPosition = 0;
        }
        this.mViewPager.setAdapter(new TouchImageAdapter(getSupportFragmentManager(), this.mImageList));
        this.mViewPager.setOffscreenPageLimit(1);
        this.mViewPager.setCurrentItem(this.mCurrentItemPosition, false);
        this.controllerView.onPageSelected(this.mCurrentItemPosition, this.mImageList.get(this.mCurrentItemPosition), this.mImageList.size());
        this.mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.ypx.imagepicker.activity.preview.MultiImagePreviewActivity.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MultiImagePreviewActivity.this.mCurrentItemPosition = i;
                MultiImagePreviewActivity.this.controllerView.onPageSelected(MultiImagePreviewActivity.this.mCurrentItemPosition, (ImageItem) MultiImagePreviewActivity.this.mImageList.get(MultiImagePreviewActivity.this.mCurrentItemPosition), MultiImagePreviewActivity.this.mImageList.size());
            }
        });
    }

    public void onPreviewItemClick(ImageItem imageItem) throws Resources.NotFoundException {
        this.mViewPager.setCurrentItem(this.mImageList.indexOf(imageItem), false);
    }

    public IPickerPresenter getPresenter() {
        return this.presenter;
    }

    public PreviewControllerView getControllerView() {
        return this.controllerView;
    }

    static class TouchImageAdapter extends FragmentStatePagerAdapter {
        private ArrayList<ImageItem> imageItems;

        TouchImageAdapter(FragmentManager fragmentManager, ArrayList<ImageItem> arrayList) {
            super(fragmentManager, 1);
            this.imageItems = arrayList;
            if (arrayList == null) {
                this.imageItems = new ArrayList<>();
            }
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.imageItems.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            return SinglePreviewFragment.newInstance(this.imageItems.get(i));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        PickerActivityManager.removeActivity(this);
        ImageSet imageSet = currentImageSet;
        if (imageSet == null || imageSet.imageItems == null) {
            return;
        }
        currentImageSet.imageItems.clear();
        currentImageSet = null;
    }

    public static class SinglePreviewFragment extends Fragment {
        static final String KEY_URL = "key_url";
        private ImageItem imageItem;

        static SinglePreviewFragment newInstance(ImageItem imageItem) {
            SinglePreviewFragment singlePreviewFragment = new SinglePreviewFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(KEY_URL, imageItem);
            singlePreviewFragment.setArguments(bundle);
            return singlePreviewFragment;
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            Bundle arguments = getArguments();
            if (arguments == null) {
                return;
            }
            this.imageItem = (ImageItem) arguments.getSerializable(KEY_URL);
        }

        PreviewControllerView getControllerView() {
            return ((MultiImagePreviewActivity) getActivity()).getControllerView();
        }

        IPickerPresenter getPresenter() {
            return ((MultiImagePreviewActivity) getActivity()).getPresenter();
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return getControllerView().getItemView(this, this.imageItem, getPresenter());
        }
    }
}
