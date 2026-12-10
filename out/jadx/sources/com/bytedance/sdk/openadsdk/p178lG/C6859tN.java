package com.bytedance.sdk.openadsdk.p178lG;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.DSW.YFl;
import com.bytedance.sdk.component.p114Sg.YFl.AlY;
import com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl.NjR;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.qsH;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.NjR.C6278tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.p178lG.YFl.C6858tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.lG.tN */
/* JADX INFO: loaded from: classes11.dex */
public class C6859tN {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C6859tN YFl;

    /* JADX INFO: renamed from: Sg */
    private final YFl f67167Sg;

    /* JADX INFO: renamed from: tN */
    private C6858tN f67168tN;

    private C6859tN(Context context) {
        YFl.C28271YFl c28271YFl = new YFl.C28271YFl();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        YFl YFl2 = c28271YFl.YFl(10000L, timeUnit).m56737Sg(10000L, timeUnit).m56738tN(10000L, timeUnit).YFl(true).YFl();
        this.f67167Sg = YFl2;
        com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl.YFl.YFl(new NjR() { // from class: com.bytedance.sdk.openadsdk.lG.tN.1
            @Override // com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl.NjR
            /* JADX INFO: renamed from: Sg */
            public boolean mo56851Sg() {
                return rkt.JwO().mo59647ZS();
            }

            @Override // com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl.NjR
            public ExecutorService YFl() {
                if (rkt.JwO().mo59647ZS()) {
                    return C6979mn.m60179nc();
                }
                return null;
            }
        });
        AlY alYYFl = YFl2.m56735wN().YFl();
        if (alYYFl != null) {
            alYYFl.YFl(32);
        }
    }

    private void AlY() {
        if (this.f67168tN == null) {
            this.f67168tN = new C6858tN();
        }
    }

    public static C6859tN YFl() {
        if (YFl == null) {
            synchronized (C6859tN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6859tN(C6707lG.YFl());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m59796Sg() {
        return this.f67167Sg;
    }

    public void YFl(int i3, final ImageView imageView, final Wwa wwa) {
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(wwa.mo59357vc()).YFl(i3).mo57736Sg(i3).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(C6278tN.YFl(wwa, wwa.mo59357vc(), imageView));
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.lG.tN.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (imageView.getDrawable() != null) {
                        Intent intent = new Intent();
                        String strDSW = wwa.DSW();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(strDSW));
                        try {
                            C6125Sg.YFl(C6707lG.YFl(), intent, null);
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    public void YFl(C6709EH c6709eh, ImageView imageView, Wwa wwa) {
        if (c6709eh == null || TextUtils.isEmpty(c6709eh.YFl()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(c6709eh).mo57738tN(2).YFl(C6278tN.YFl(wwa, c6709eh.YFl(), imageView));
    }

    public void YFl(String str, int i3, int i4, ImageView imageView, Wwa wwa) {
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(str).YFl(i3).mo57736Sg(i4).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(C6278tN.YFl(wwa, str, imageView));
    }

    public void YFl(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.NjR.AlY.YFl(str).mo57738tN(2).YFl(new qsH() { // from class: com.bytedance.sdk.openadsdk.lG.tN.4
            @Override // com.bytedance.sdk.component.p138wN.qsH
            public Bitmap YFl(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(view2.getContext(), bitmap, 10);
            }
        }).YFl(new com.bytedance.sdk.component.p138wN.rkt<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.lG.tN.3
            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(int i3, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.p138wN.rkt
            public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
                final View view2;
                if (interfaceC6197eT == null) {
                    return;
                }
                final Bitmap bitmapMo57732Sg = interfaceC6197eT.mo57732Sg();
                if (!(bitmapMo57732Sg instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (!C6979mn.m60185wN()) {
                    view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.lG.tN.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            View view3 = view2;
                            if (view3 instanceof ImageView) {
                                ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) bitmapMo57732Sg));
                            } else {
                                view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) bitmapMo57732Sg));
                            }
                        }
                    });
                } else if (view2 instanceof ImageView) {
                    ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), bitmapMo57732Sg));
                } else {
                    view2.setBackground(new BitmapDrawable(view2.getResources(), bitmapMo57732Sg));
                }
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public C6858tN m59797tN() {
        AlY();
        return this.f67168tN;
    }
}
