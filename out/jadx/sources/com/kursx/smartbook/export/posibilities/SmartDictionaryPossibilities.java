package com.kursx.smartbook.export.posibilities;

import android.content.Context;
import com.applovin.sdk.AppLovinEventTypes;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\f\u0010\u000fR\u001a\u0010\u0017\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0016\u0010\u000fR\u001a\u0010\u001a\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001b\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u001a\u0010\u001d\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u001c\u0010\u000fR\u001a\u0010\"\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/export/posibilities/SmartDictionaryPossibilities;", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "<init>", "()V", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "i", "h", "", "a", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "edit", "c", "remove", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, AppLovinEventTypes.USER_EXECUTED_SEARCH, "settings", "g", "clear", "f", "getOrdering", "ordering", "books", "getDate", "date", "", "I", "getApp", "()I", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SmartDictionaryPossibilities implements SynchronizationPossibilities {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean clear;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean books;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean date;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean edit = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean remove = true;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean search = true;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean settings = true;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean ordering = true;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int app = SynchronizationApp.SmartDictionary.getId();

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: a, reason: from getter */
    public boolean getSettings() {
        return this.settings;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getEdit() {
        return this.edit;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getRemove() {
        return this.remove;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getSearch() {
        return this.search;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: e */
    public String mo102726e(Context context) {
        Intrinsics.m151744j(context, "context");
        String string = context.getString(R.string.f117839p6);
        Intrinsics.m151743i(string, "getString(...)");
        return string;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getBooks() {
        return this.books;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getClear() {
        return this.clear;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    public boolean getDate() {
        return this.date;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: h */
    public String mo102729h(Context context) {
        Intrinsics.m151744j(context, "context");
        String string = context.getString(R.string.f117487D0);
        Intrinsics.m151743i(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{mo102726e(context)}, 1));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    @Override // com.kursx.smartbook.shared.SynchronizationPossibilities
    /* JADX INFO: renamed from: i */
    public String mo102730i(Context context) {
        Intrinsics.m151744j(context, "context");
        String string = context.getString(R.string.f117658W0);
        Intrinsics.m151743i(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{mo102726e(context)}, 1));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }
}
