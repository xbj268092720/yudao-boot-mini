package com.ypx.imagepicker.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.ypx.imagepicker.ImagePicker;
import com.ypx.imagepicker.activity.preview.MultiImagePreviewActivity;
import com.ypx.imagepicker.bean.ImageItem;
import com.ypx.imagepicker.helper.recyclerviewitemhelper.ItemTouchHelperAdapter;
import com.ypx.imagepicker.presenter.IPickerPresenter;
import com.ypx.imagepicker.widget.ShowTypeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class MultiPreviewAdapter extends RecyclerView.Adapter<ViewHolder> implements ItemTouchHelperAdapter {
    private Context context;
    private IPickerPresenter presenter;
    private ImageItem previewImageItem;
    private ArrayList<ImageItem> previewList;

    @Override // com.ypx.imagepicker.helper.recyclerviewitemhelper.ItemTouchHelperAdapter
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // com.ypx.imagepicker.helper.recyclerviewitemhelper.ItemTouchHelperAdapter
    public void onItemDismiss(int i) {
    }

    public void setPreviewImageItem(ImageItem imageItem) {
        this.previewImageItem = imageItem;
        notifyDataSetChanged();
    }

    public MultiPreviewAdapter(ArrayList<ImageItem> arrayList, IPickerPresenter iPickerPresenter) {
        this.previewList = arrayList;
        this.presenter = iPickerPresenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        this.context = viewGroup.getContext();
        ShowTypeImageView showTypeImageView = new ShowTypeImageView(this.context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(dp(60.0f), dp(60.0f));
        marginLayoutParams.leftMargin = dp(8.0f);
        marginLayoutParams.rightMargin = dp(8.0f);
        marginLayoutParams.topMargin = dp(15.0f);
        marginLayoutParams.bottomMargin = dp(15.0f);
        showTypeImageView.setLayoutParams(marginLayoutParams);
        showTypeImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new ViewHolder(showTypeImageView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        final ImageItem imageItem = this.previewList.get(i);
        ImageItem imageItem2 = this.previewImageItem;
        viewHolder.imageView.setSelect(imageItem2 != null && imageItem2.equals(imageItem), ImagePicker.getThemeColor());
        viewHolder.imageView.setTypeFromImage(imageItem);
        viewHolder.imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ypx.imagepicker.adapter.MultiPreviewAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Resources.NotFoundException {
                if (MultiPreviewAdapter.this.context instanceof MultiImagePreviewActivity) {
                    ((MultiImagePreviewActivity) MultiPreviewAdapter.this.context).onPreviewItemClick(imageItem);
                }
            }
        });
        this.presenter.displayImage(viewHolder.imageView, imageItem, 0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.previewList.size();
    }

    public int dp(float f) {
        if (this.context == null) {
            return 0;
        }
        return (int) ((f * r0.getResources().getDisplayMetrics().density) + 0.5d);
    }

    @Override // com.ypx.imagepicker.helper.recyclerviewitemhelper.ItemTouchHelperAdapter
    public boolean onItemMove(int i, int i2) {
        ArrayList<ImageItem> arrayList;
        try {
            arrayList = this.previewList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (arrayList != null && i < arrayList.size() && i2 < this.previewList.size()) {
            Collections.swap(this.previewList, i, i2);
            notifyItemMoved(i, i2);
            return true;
        }
        return true;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private ShowTypeImageView imageView;

        ViewHolder(View view) {
            super(view);
            this.imageView = (ShowTypeImageView) view;
        }
    }
}
