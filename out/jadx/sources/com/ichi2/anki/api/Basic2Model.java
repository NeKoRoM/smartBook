package com.ichi2.anki.api;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007¨\u0006\u000f"}, m150671d2 = {"Lcom/ichi2/anki/api/Basic2Model;", "", "<init>", "()V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/String;", "FIELDS", "c", "CARD_NAMES", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "QFMT", "e", "AFMT", "anki_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Basic2Model {

    /* JADX INFO: renamed from: a */
    public static final Basic2Model f95308a = new Basic2Model();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String[] FIELDS = {"Front", "Back"};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final String[] CARD_NAMES = {"Card 1", "Card 2"};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final String[] QFMT = {"{{Front}}", "{{Back}}"};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final String[] AFMT = {"{{FrontSide}}\n\n<hr id=\"answer\">\n\n{{Back}}", "{{FrontSide}}\n\n<hr id=\"answer\">\n\n{{Front}}"};

    private Basic2Model() {
    }
}
