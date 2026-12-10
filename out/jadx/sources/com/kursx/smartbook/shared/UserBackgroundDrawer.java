package com.kursx.smartbook.shared;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/shared/UserBackgroundDrawer;", "", "<init>", "()V", "Landroid/view/View;", "paragraph", "Landroid/graphics/Bitmap;", "bmp", "", "changeHeight", "", "e", "(Landroid/view/View;Landroid/graphics/Bitmap;Z)V", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;)V", "", "res", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;IZ)V", "Ljava/io/File;", C14170v8.h.f104164b, "f", "(Landroid/view/View;Ljava/io/File;Z)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UserBackgroundDrawer {

    /* JADX INFO: renamed from: a */
    public static final UserBackgroundDrawer f118037a = new UserBackgroundDrawer();

    private UserBackgroundDrawer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m108577c(View view, Preferences preferences, FilesManager filesManager, Colors colors) {
        SBResources sBResources = SBResources.f117956a;
        Resources resources = view.getContext().getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108447h(resources, preferences)) {
            UserBackgroundDrawer userBackgroundDrawer = f118037a;
            Context context = view.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            m108580h(userBackgroundDrawer, view, filesManager.m101110e(context), false, 4, null);
        } else {
            Resources resources2 = view.getContext().getResources();
            Intrinsics.m151743i(resources2, "getResources(...)");
            if (sBResources.m108441b(resources2, preferences) != 0) {
                UserBackgroundDrawer userBackgroundDrawer2 = f118037a;
                Resources resources3 = view.getContext().getResources();
                Intrinsics.m151743i(resources3, "getResources(...)");
                m108579g(userBackgroundDrawer2, view, sBResources.m108441b(resources3, preferences), false, 4, null);
            } else if (view instanceof CardView) {
                CardView cardView = (CardView) view;
                Context context2 = cardView.getContext();
                Intrinsics.m151743i(context2, "getContext(...)");
                cardView.setCardBackgroundColor(colors.m108902g(context2));
            } else {
                Context context3 = view.getContext();
                Intrinsics.m151743i(context3, "getContext(...)");
                view.setBackgroundColor(colors.m108902g(context3));
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    private final void m108578e(View paragraph, Bitmap bmp, boolean changeHeight) {
        if (bmp == null) {
            return;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(paragraph.getResources(), bmp);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        bitmapDrawable.setTileModeXY(tileMode, tileMode);
        int height = paragraph.getHeight();
        paragraph.setBackground(bitmapDrawable);
        if (!changeHeight || height == 0) {
            return;
        }
        paragraph.getLayoutParams().height = height;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m108579g(UserBackgroundDrawer userBackgroundDrawer, View view, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            z2 = true;
        }
        userBackgroundDrawer.m108582d(view, i3, z2);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m108580h(UserBackgroundDrawer userBackgroundDrawer, View view, File file, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        userBackgroundDrawer.m108583f(view, file, z2);
    }

    /* JADX INFO: renamed from: b */
    public final void m108581b(final View paragraph, final FilesManager filesManager, final Preferences prefs, final Colors colors) {
        Intrinsics.m151744j(paragraph, "paragraph");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        ViewExtensionsKt.m108788i(paragraph, 1L, null, new Function0() { // from class: com.kursx.smartbook.shared.f1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UserBackgroundDrawer.m108577c(paragraph, prefs, filesManager, colors);
            }
        }, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m108582d(View paragraph, int res, boolean changeHeight) {
        Intrinsics.m151744j(paragraph, "paragraph");
        try {
            m108578e(paragraph, BitmapFactory.decodeResource(paragraph.getResources(), res), changeHeight);
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m108583f(View paragraph, File file, boolean changeHeight) {
        Intrinsics.m151744j(paragraph, "paragraph");
        Intrinsics.m151744j(file, "file");
        try {
            m108578e(paragraph, BitmapFactory.decodeFile(file.getAbsolutePath()), changeHeight);
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
    }
}
