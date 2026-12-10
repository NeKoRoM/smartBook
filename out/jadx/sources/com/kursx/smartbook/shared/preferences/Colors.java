package com.kursx.smartbook.shared.preferences;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import androidx.core.content.ContextCompat;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.res.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0011J\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/shared/preferences/Colors;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "Lcom/kursx/smartbook/prefs/KeyValue;", "", "night", "day", "Landroid/content/res/Resources;", "resources", "f", "(Lcom/kursx/smartbook/prefs/KeyValue;Lcom/kursx/smartbook/prefs/KeyValue;Landroid/content/res/Resources;)I", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "j", "e", "c", "g", "i", "", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/res/Resources;)Z", "status", "l", "(ILandroid/content/Context;)I", "Lcom/kursx/smartbook/prefs/Preferences;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Colors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    public Colors(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
    }

    /* JADX INFO: renamed from: f */
    private final int m108896f(KeyValue night, KeyValue day, Resources resources) {
        return m108906k(resources) ? this.prefs.m104943d(night) : this.prefs.m104943d(day);
    }

    /* JADX INFO: renamed from: a */
    public final int m108897a(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_BIONIC_COLOR.f112622c, Integer.valueOf(m108900d(context)));
        KeyValue keyValue2 = new KeyValue(SBKey.BIONIC_COLOR.f112578c, Integer.valueOf(m108900d(context)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: b */
    public final int m108898b(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_BIONIC_TRANSLATION_COLOR.f112623c, Integer.valueOf(m108905j(context)));
        KeyValue keyValue2 = new KeyValue(SBKey.BIONIC_TRANSLATION_COLOR.f112579c, Integer.valueOf(m108905j(context)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: c */
    public final int m108899c(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_BUTTONS_COLOR.f112624c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114206r)));
        KeyValue keyValue2 = new KeyValue(SBKey.BUTTONS_COLOR.f112584c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114183H)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: d */
    public final int m108900d(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_TEXT_COLOR.f112630c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114213y)));
        KeyValue keyValue2 = new KeyValue(SBKey.TEXT_COLOR.f112725c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114198j)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: e */
    public final int m108901e(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_HIGHLIGHT_COLOR.f112625c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114214z)));
        KeyValue keyValue2 = new KeyValue(SBKey.HIGHLIGHT_COLOR.f112601c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114183H)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: g */
    public final int m108902g(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_BCG_COLOR.f112621c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114197i)));
        KeyValue keyValue2 = new KeyValue(SBKey.BCG_COLOR.f112577c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114188M)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: h */
    public final int m108903h(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c, Integer.valueOf(m108900d(context)));
        KeyValue keyValue2 = new KeyValue(SBKey.RECOMMENDATIONS_COLOR.f112655c, Integer.valueOf(m108900d(context)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: i */
    public final int m108904i(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_SAVED_COLOR.f112629c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114209u)));
        KeyValue keyValue2 = new KeyValue(SBKey.SAVED_COLOR.f112665c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114208t)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: j */
    public final int m108905j(Context context) {
        Intrinsics.m151744j(context, "context");
        KeyValue keyValue = new KeyValue(SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114206r)));
        KeyValue keyValue2 = new KeyValue(SBKey.TRANSLATED_TEXT_COLOR.f112727c, Integer.valueOf(ContextCompat.getColor(context, R.color.f114208t)));
        Resources resources = context.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return m108896f(keyValue, keyValue2, resources);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m108906k(Resources resources) {
        Intrinsics.m151744j(resources, "resources");
        return (resources.getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: l */
    public final int m108907l(int status, Context context) {
        Intrinsics.m151744j(context, "context");
        if (status == 0) {
            return m108904i(context);
        }
        if (status == 1) {
            return ContextCompat.getColor(context, R.color.f114177B);
        }
        Object objEvaluate = new ArgbEvaluator().evaluate(status / 100.0f, Integer.valueOf(m108904i(context)), Integer.valueOf(m108900d(context)));
        Intrinsics.m151742h(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objEvaluate).intValue();
    }
}
