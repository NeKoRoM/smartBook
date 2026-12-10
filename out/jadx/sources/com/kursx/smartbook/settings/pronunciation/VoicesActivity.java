package com.kursx.smartbook.settings.pronunciation;

import android.os.Bundle;
import android.speech.tts.Voice;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.thoughtbot.expandablerecyclerview.models.ExpandableGroup;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/VoicesActivity;", "Lcom/kursx/smartbook/shared/BottomActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/TTS;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/TTS;", "C0", "()Lcom/kursx/smartbook/shared/TTS;", "setTts", "(Lcom/kursx/smartbook/shared/TTS;)V", "tts", "Lcom/kursx/smartbook/shared/ABTesting;", "l", "Lcom/kursx/smartbook/shared/ABTesting;", "getAbTesting", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/prefs/Preferences;", "m", "Lcom/kursx/smartbook/prefs/Preferences;", "B0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/LanguageStorage;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/LanguageStorage;", "A0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/db/dao/BooksDao;", "o", "Lcom/kursx/smartbook/db/dao/BooksDao;", "z0", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "setBooksDao", "(Lcom/kursx/smartbook/db/dao/BooksDao;)V", "booksDao", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class VoicesActivity extends Hilt_VoicesActivity {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TTS tts;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public BooksDao booksDao;

    /* JADX INFO: renamed from: A0 */
    public final LanguageStorage m107406A0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    public final Preferences m107407B0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final TTS m107408C0() {
        TTS tts = this.tts;
        if (tts != null) {
            return tts;
        }
        Intrinsics.m151734B("tts");
        return null;
    }

    @Override // com.kursx.smartbook.settings.pronunciation.Hilt_VoicesActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f115413J);
        View viewFindViewById = findViewById(R.id.f115393u0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        HashMap map = new HashMap();
        for (Voice voice : m107408C0().m108544z()) {
            String language = voice.getLocale().getLanguage();
            String language2 = "pt";
            if (Intrinsics.m151739e(language, "pt")) {
                String country = voice.getLocale().getCountry();
                Intrinsics.m151743i(country, "getCountry(...)");
                if (Intrinsics.m151739e(StringExtensionsKt.m108765d(country), TtmlNode.TAG_BR)) {
                    language2 = "pt_br";
                }
            } else {
                language2 = "zh";
                if (Intrinsics.m151739e(language, "zh")) {
                    String country2 = voice.getLocale().getCountry();
                    Intrinsics.m151743i(country2, "getCountry(...)");
                    if (Intrinsics.m151739e(StringExtensionsKt.m108765d(country2), "tw")) {
                        language2 = "zhtw";
                    }
                } else {
                    language2 = voice.getLocale().getLanguage();
                }
            }
            String strM108348n = m107406A0().m108348n(language2);
            if (!map.containsKey(strM108348n)) {
                map.put(strM108348n, new ArrayList());
            }
            ((ArrayList) MapsKt.m151207l(map, strM108348n)).add(voice);
        }
        final List listMo101448n = m107409z0().mo101448n();
        TTS ttsM107408C0 = m107408C0();
        Preferences preferencesM107407B0 = m107407B0();
        LanguageStorage languageStorageM107406A0 = m107406A0();
        Set setEntrySet = map.entrySet();
        Intrinsics.m151743i(setEntrySet, "<get-entries>(...)");
        List<Map.Entry> listD1 = CollectionsKt.m151116d1(setEntrySet, new Comparator() { // from class: com.kursx.smartbook.settings.pronunciation.VoicesActivity$onCreate$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Boolean.valueOf(listMo101448n.contains(((Map.Entry) obj2).getKey())), Boolean.valueOf(listMo101448n.contains(((Map.Entry) obj).getKey())));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listD1, 10));
        for (Map.Entry entry : listD1) {
            Object key = entry.getKey();
            Intrinsics.m151743i(key, "<get-key>(...)");
            Object value = entry.getValue();
            Intrinsics.m151743i(value, "<get-value>(...)");
            arrayList.add(new LanguageVoiceGroup((String) key, (ArrayList) value));
        }
        VoicesAdapter voicesAdapter = new VoicesAdapter(ttsM107408C0, preferencesM107407B0, languageStorageM107406A0, arrayList);
        for (ExpandableGroup expandableGroup : voicesAdapter.m119692h()) {
            Intrinsics.m151742h(expandableGroup, "null cannot be cast to non-null type com.kursx.smartbook.settings.pronunciation.LanguageVoiceGroup");
            if (listMo101448n.contains(((LanguageVoiceGroup) expandableGroup).getLanguage())) {
                voicesAdapter.m119694n(expandableGroup);
            }
        }
        recyclerView.setAdapter(voicesAdapter);
    }

    /* JADX INFO: renamed from: z0 */
    public final BooksDao m107409z0() {
        BooksDao booksDao = this.booksDao;
        if (booksDao != null) {
            return booksDao;
        }
        Intrinsics.m151734B("booksDao");
        return null;
    }
}
