package com.bytedance.sdk.openadsdk.multipro.p181tN;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.AlY;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class YFl implements com.bytedance.sdk.openadsdk.multipro.YFl {
    private static InterfaceC6173vc AlY() {
        try {
            if (C6707lG.YFl() != null) {
                return com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59830Sg() {
        if (C6707lG.YFl() == null) {
            return false;
        }
        try {
            InterfaceC6173vc interfaceC6173vcAlY = AlY();
            if (interfaceC6173vcAlY != null) {
                return C13781a.f101796g.equals(interfaceC6173vcAlY.YFl(Uri.parse(m59832wN() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean YFl(String str) {
        if (C6707lG.YFl() == null) {
            return false;
        }
        try {
            InterfaceC6173vc interfaceC6173vcAlY = AlY();
            if (interfaceC6173vcAlY != null) {
                return C13781a.f101796g.equals(interfaceC6173vcAlY.YFl(Uri.parse(m59832wN() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public static String m59831tN() {
        if (C6707lG.YFl() == null) {
            return null;
        }
        try {
            InterfaceC6173vc interfaceC6173vcAlY = AlY();
            if (interfaceC6173vcAlY != null) {
                return interfaceC6173vcAlY.YFl(Uri.parse(m59832wN() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: wN */
    private static String m59832wN() {
        return AlY.f67175Sg + "/t_frequent/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public int YFl(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Cursor YFl(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public Uri YFl(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    @NonNull
    public String YFl() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.YFl
    public String YFl(@NonNull Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.DSW.YFl.YFl().YFl(uri.getQueryParameter("rit")) ? C13781a.f101796g : "false";
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.DSW.YFl.YFl().m58664Sg() ? C13781a.f101796g : "false";
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.DSW.YFl.YFl().m58665tN();
        }
        return null;
    }
}
