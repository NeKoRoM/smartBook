package com.kursx.smartbook.settings.reader.colors;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.shared.SBResources;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R<\u0010%\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\"j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R*\u0010\u0018\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)\"\u0004\b'\u0010*¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/colors/ColorPreferences;", "colorPreferences", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/colors/ColorPreferences;)V", "Lkotlin/Function1;", "", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "(Lkotlin/jvm/functions/Function1;)V", "e", "()V", "Lcom/kursx/smartbook/settings/reader/InterfaceSettingsActivity;", "activity", "", C14170v8.h.f104159W, "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/settings/reader/InterfaceSettingsActivity;Ljava/lang/String;I)V", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/colors/ColorPreferences;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "listeners", "value", "f", "I", "()I", "(I)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ActivityScoped
@SourceDebugExtension
public final class ColorPicker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ColorPreferences colorPreferences;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ArrayList listeners;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int color;

    public ColorPicker(Context context, Preferences prefs, Colors colors, ColorPreferences colorPreferences) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(colorPreferences, "colorPreferences");
        this.context = context;
        this.prefs = prefs;
        this.colors = colors;
        this.colorPreferences = colorPreferences;
        this.listeners = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m107593a(Function1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listeners.add(listener);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public final Integer m107595c(String key) {
        Intrinsics.m151744j(key, "key");
        switch (key.hashCode()) {
            case -2053411152:
                if (key.equals("LEARNT")) {
                    return Integer.valueOf(this.colorPreferences.m101011c(ContextExtensionsKt.m101029a(this.context)));
                }
                return null;
            case -1843176421:
                if (key.equals("SOURCE")) {
                    return Integer.valueOf(this.colors.m108900d(this.context));
                }
                return null;
            case -847101650:
                if (key.equals("BACKGROUND")) {
                    return Integer.valueOf(this.colors.m108902g(this.context));
                }
                return null;
            case -705735750:
                if (key.equals("RECOMMENDATIONS")) {
                    return Integer.valueOf(this.colors.m108903h(this.context));
                }
                return null;
            case 82780809:
                if (key.equals("WORDS")) {
                    return Integer.valueOf(this.colors.m108904i(this.context));
                }
                return null;
            case 312313489:
                if (key.equals("TRANSLATION")) {
                    return Integer.valueOf(this.colors.m108905j(this.context));
                }
                return null;
            case 959335265:
                if (key.equals("BUTTONS")) {
                    return Integer.valueOf(this.colors.m108899c(this.context));
                }
                return null;
            case 1828554962:
                if (key.equals("BIONIC_TRANSLATION")) {
                    return Integer.valueOf(this.colors.m108898b(this.context));
                }
                return null;
            case 1959371776:
                if (key.equals("BIONIC")) {
                    return Integer.valueOf(this.colors.m108897a(this.context));
                }
                return null;
            case 2105384084:
                if (key.equals("HIGHLIGHT")) {
                    return Integer.valueOf(this.colors.m108901e(this.context));
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public final void m107596d(InterfaceSettingsActivity activity, String key, int color) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(key, "key");
        switch (key.hashCode()) {
            case -2053411152:
                if (key.equals("LEARNT")) {
                    this.colorPreferences.m101012d(ContextExtensionsKt.m101029a(activity), color);
                }
                break;
            case -1843176421:
                if (key.equals("SOURCE")) {
                    Preferences preferences = this.prefs;
                    SBResources sBResources = SBResources.f117956a;
                    Resources resources = activity.getResources();
                    Intrinsics.m151743i(resources, "getResources(...)");
                    preferences.m104929A(sBResources.m108448i(resources) ? SBKey.NIGHT_TEXT_COLOR.f112630c : SBKey.TEXT_COLOR.f112725c, color);
                }
                break;
            case -847101650:
                if (key.equals("BACKGROUND")) {
                    Preferences preferences2 = this.prefs;
                    SBResources sBResources2 = SBResources.f117956a;
                    Resources resources2 = activity.getResources();
                    Intrinsics.m151743i(resources2, "getResources(...)");
                    preferences2.m104929A(sBResources2.m108448i(resources2) ? SBKey.NIGHT_BCG_COLOR.f112621c : SBKey.BCG_COLOR.f112577c, color);
                }
                break;
            case -705735750:
                if (key.equals("RECOMMENDATIONS")) {
                    Preferences preferences3 = this.prefs;
                    SBResources sBResources3 = SBResources.f117956a;
                    Resources resources3 = activity.getResources();
                    Intrinsics.m151743i(resources3, "getResources(...)");
                    preferences3.m104929A(sBResources3.m108448i(resources3) ? SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c : SBKey.RECOMMENDATIONS_COLOR.f112655c, color);
                }
                break;
            case 82780809:
                if (key.equals("WORDS")) {
                    Preferences preferences4 = this.prefs;
                    SBResources sBResources4 = SBResources.f117956a;
                    Resources resources4 = activity.getResources();
                    Intrinsics.m151743i(resources4, "getResources(...)");
                    preferences4.m104929A(sBResources4.m108448i(resources4) ? SBKey.NIGHT_SAVED_COLOR.f112629c : SBKey.SAVED_COLOR.f112665c, color);
                }
                break;
            case 312313489:
                if (key.equals("TRANSLATION")) {
                    Preferences preferences5 = this.prefs;
                    SBResources sBResources5 = SBResources.f117956a;
                    Resources resources5 = activity.getResources();
                    Intrinsics.m151743i(resources5, "getResources(...)");
                    preferences5.m104929A(sBResources5.m108448i(resources5) ? SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c : SBKey.TRANSLATED_TEXT_COLOR.f112727c, color);
                }
                break;
            case 959335265:
                if (key.equals("BUTTONS")) {
                    Preferences preferences6 = this.prefs;
                    SBResources sBResources6 = SBResources.f117956a;
                    Resources resources6 = activity.getResources();
                    Intrinsics.m151743i(resources6, "getResources(...)");
                    preferences6.m104929A(sBResources6.m108448i(resources6) ? SBKey.NIGHT_BUTTONS_COLOR.f112624c : SBKey.BUTTONS_COLOR.f112584c, color);
                }
                break;
            case 1828554962:
                if (key.equals("BIONIC_TRANSLATION")) {
                    Preferences preferences7 = this.prefs;
                    SBResources sBResources7 = SBResources.f117956a;
                    Resources resources7 = activity.getResources();
                    Intrinsics.m151743i(resources7, "getResources(...)");
                    preferences7.m104929A(sBResources7.m108448i(resources7) ? SBKey.NIGHT_BIONIC_TRANSLATION_COLOR.f112623c : SBKey.BIONIC_TRANSLATION_COLOR.f112579c, color);
                }
                break;
            case 1959371776:
                if (key.equals("BIONIC")) {
                    Preferences preferences8 = this.prefs;
                    SBResources sBResources8 = SBResources.f117956a;
                    Resources resources8 = activity.getResources();
                    Intrinsics.m151743i(resources8, "getResources(...)");
                    preferences8.m104929A(sBResources8.m108448i(resources8) ? SBKey.NIGHT_BIONIC_COLOR.f112622c : SBKey.BIONIC_COLOR.f112578c, color);
                }
                break;
            case 2105384084:
                if (key.equals("HIGHLIGHT")) {
                    Preferences preferences9 = this.prefs;
                    SBResources sBResources9 = SBResources.f117956a;
                    Resources resources9 = activity.getResources();
                    Intrinsics.m151743i(resources9, "getResources(...)");
                    preferences9.m104929A(sBResources9.m108448i(resources9) ? SBKey.NIGHT_HIGHLIGHT_COLOR.f112625c : SBKey.HIGHLIGHT_COLOR.f112601c, color);
                }
                break;
        }
        activity.m107488M0();
    }

    /* JADX INFO: renamed from: e */
    public final void m107597e() {
        this.listeners.clear();
    }

    /* JADX INFO: renamed from: f */
    public final void m107598f(int i3) {
        if (this.color != i3) {
            this.color = i3;
            Iterator it = this.listeners.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(Integer.valueOf(i3));
            }
        }
    }
}
