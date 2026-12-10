package com.kursx.smartbook.dictionary.settings;

import com.google.gson.Gson;
import com.json.C13467f5;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010&\"\u0004\b'\u0010\u0015¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "", "partOfSpeech", "", "isChecked", "", "h", "(Ljava/lang/String;Z)V", "", "i", "(IZ)V", "book", "e", "f", "date", "g", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", C13467f5.f100133t, CampaignEx.JSON_KEY_AD_K, "(I)V", "a", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "c", "()Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "value", "()Ljava/lang/String;", "j", "filter", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DictionarySettingsManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DictionaryOrderAndFiltersDto sortAndFilters;

    public DictionarySettingsManager(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
        Gson gson = new Gson();
        SBKey.DICTIONARY_SETTINGS dictionary_settings = SBKey.DICTIONARY_SETTINGS.f112588c;
        String strM87090v = new Gson().m87090v(new DictionaryOrderAndFiltersDto(0, new HashSet(), new HashSet(), null, null, null, null, 120, null));
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        Object objM87082m = gson.m87082m(prefs.m104947h(dictionary_settings, strM87090v), DictionaryOrderAndFiltersDto.class);
        Intrinsics.m151743i(objM87082m, "fromJson(...)");
        this.sortAndFilters = (DictionaryOrderAndFiltersDto) objM87082m;
    }

    /* JADX INFO: renamed from: a */
    public final void m102437a() {
        this.sortAndFilters.m108625c();
        Preferences preferences = this.prefs;
        SBKey.DICTIONARY_SETTINGS dictionary_settings = SBKey.DICTIONARY_SETTINGS.f112588c;
        String strM87090v = new Gson().m87090v(this.sortAndFilters);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferences.m104931C(dictionary_settings, strM87090v);
    }

    /* JADX INFO: renamed from: b */
    public final String m102438b() {
        String filter = this.sortAndFilters.getFilter();
        return filter == null ? "" : filter;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DictionaryOrderAndFiltersDto getSortAndFilters() {
        return this.sortAndFilters;
    }

    /* JADX INFO: renamed from: d */
    public final void m102440d() {
        Preferences preferences = this.prefs;
        SBKey.DICTIONARY_SETTINGS dictionary_settings = SBKey.DICTIONARY_SETTINGS.f112588c;
        String strM87090v = new Gson().m87090v(this.sortAndFilters);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        preferences.m104931C(dictionary_settings, strM87090v);
    }

    /* JADX INFO: renamed from: e */
    public final void m102441e(String book, boolean isChecked) {
        Intrinsics.m151744j(book, "book");
        this.sortAndFilters.m108626d(book, isChecked);
        m102440d();
    }

    /* JADX INFO: renamed from: f */
    public final void m102442f(String book, boolean isChecked) {
        Intrinsics.m151744j(book, "book");
        this.sortAndFilters.m108627e(book, isChecked);
        m102440d();
    }

    /* JADX INFO: renamed from: g */
    public final void m102443g(String date) {
        this.sortAndFilters.m108638t(date);
        m102440d();
    }

    /* JADX INFO: renamed from: h */
    public final void m102444h(String partOfSpeech, boolean isChecked) {
        Intrinsics.m151744j(partOfSpeech, "partOfSpeech");
        if (isChecked) {
            this.sortAndFilters.getDisabledLanguages().remove(partOfSpeech);
        } else {
            this.sortAndFilters.getDisabledLanguages().add(partOfSpeech);
        }
        m102440d();
    }

    /* JADX INFO: renamed from: i */
    public final void m102445i(int partOfSpeech, boolean isChecked) {
        if (isChecked) {
            this.sortAndFilters.getDisabledPartsOfSpeech().remove(Integer.valueOf(partOfSpeech));
        } else {
            this.sortAndFilters.getDisabledPartsOfSpeech().add(Integer.valueOf(partOfSpeech));
        }
        m102440d();
    }

    /* JADX INFO: renamed from: j */
    public final void m102446j(String value) {
        Intrinsics.m151744j(value, "value");
        this.sortAndFilters.m108639y(value);
    }

    /* JADX INFO: renamed from: k */
    public final void m102447k(int order) {
        this.sortAndFilters.m108640z(order);
        m102440d();
    }
}
