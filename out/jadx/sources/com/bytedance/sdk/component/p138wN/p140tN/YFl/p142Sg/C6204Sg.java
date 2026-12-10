package com.bytedance.sdk.component.p138wN.p140tN.YFl.p142Sg;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.p138wN.Wwa;
import com.bytedance.sdk.component.p138wN.p140tN.YFl.C6213tN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.Sg.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6204Sg implements Wwa {

    /* JADX INFO: renamed from: Sg */
    private int f64827Sg;
    private int YFl;

    /* JADX INFO: renamed from: tN */
    private C6213tN<String, Bitmap> f64828tN;

    public C6204Sg(int i3, int i4) {
        this.f64827Sg = i3;
        this.YFl = i4;
        this.f64828tN = new C6213tN<String, Bitmap>(i3) { // from class: com.bytedance.sdk.component.wN.tN.YFl.Sg.Sg.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.p138wN.p140tN.YFl.C6213tN
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public int mo57743Sg(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return C6204Sg.YFl(bitmap);
            }
        };
    }

    public static int YFl(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    /* JADX INFO: renamed from: Sg, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo57729Sg(String str) {
        return this.f64828tN.YFl(str) != null;
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public Bitmap YFl(String str) {
        return this.f64828tN.YFl(str);
    }

    @Override // com.bytedance.sdk.component.p138wN.YFl
    public boolean YFl(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.f64828tN.YFl(str, bitmap);
        return true;
    }
}
