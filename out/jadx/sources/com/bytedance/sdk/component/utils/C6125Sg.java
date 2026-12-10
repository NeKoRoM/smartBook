package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6125Sg {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.Sg$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    public interface YFl {
        void YFl();

        void YFl(Throwable th);
    }

    public static Activity YFl(View view) {
        View viewFindViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (viewFindViewById = rootView.findViewById(R.id.content)) == null || (context = viewFindViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }

    public static boolean YFl(Context context, Intent intent, YFl yFl) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                context.startActivity(intent);
                if (yFl == null) {
                    return true;
                }
                yFl.YFl();
                return true;
            } catch (Throwable th) {
                if (yFl != null) {
                    yFl.YFl(th);
                }
            }
        }
        return false;
    }
}
