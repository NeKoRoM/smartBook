package com.mbridge.msdk.newreward.player.iview;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public interface IECTempleView extends IBaseView {
    void addShakeView(View view);

    View getBaitClickView();

    ImageView getNoticeIV();

    IECTempleView getParentObject();

    void setBlurBackGround(Bitmap bitmap);

    void setCTAText(String str);

    void setCloseViewBtnDelayShow(int i3);

    void setHeatCount(int i3);

    void setImageBitMap(int i3, Bitmap bitmap);

    void setNLogo(int i3, String str, Drawable drawable);

    void setRatingAndUser(double d3, int i3);

    void setTextByID(int i3, String str);
}
