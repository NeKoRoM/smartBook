package com.kursx.smartbook.settings.pronunciation;

import android.speech.tts.Voice;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.RequiresApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.TTS;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter;
import com.thoughtbot.expandablerecyclerview.models.ExpandableGroup;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00112\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00112\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R2\u0010+\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0&j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'`(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/VoicesAdapter;", "Lcom/thoughtbot/expandablerecyclerview/ExpandableRecyclerViewAdapter;", "Lcom/kursx/smartbook/settings/pronunciation/VoicesGroupHolder;", "Lcom/kursx/smartbook/settings/pronunciation/VoicesChildHolder;", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", "Lcom/kursx/smartbook/settings/pronunciation/LanguageVoiceGroup;", "voices", "<init>", "(Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/LanguageStorage;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/settings/pronunciation/VoicesGroupHolder;", "s", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/settings/pronunciation/VoicesChildHolder;", "holder", "flatPosition", "Lcom/thoughtbot/expandablerecyclerview/models/ExpandableGroup;", "group", "childIndex", "", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/settings/pronunciation/VoicesChildHolder;ILcom/thoughtbot/expandablerecyclerview/models/ExpandableGroup;I)V", "r", "(Lcom/kursx/smartbook/settings/pronunciation/VoicesGroupHolder;ILcom/thoughtbot/expandablerecyclerview/models/ExpandableGroup;)V", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/TTS;", "o", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/LanguageStorage;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/HashMap;", "settings", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class VoicesAdapter extends ExpandableRecyclerViewAdapter<VoicesGroupHolder, VoicesChildHolder> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private HashMap settings;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoicesAdapter(TTS tts, Preferences prefs, LanguageStorage languageStorage, List voices) {
        super(voices);
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(voices, "voices");
        this.tts = tts;
        this.prefs = prefs;
        this.languageStorage = languageStorage;
        Object objM87083n = new Gson().m87083n(prefs.m104947h(SBKey.SETTINGS_VOICES.f112713c.m104992b(Preferences.m104927l(prefs, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null)), JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, String>>() { // from class: com.kursx.smartbook.settings.pronunciation.VoicesAdapter$settings$1
        }.m87432d());
        Intrinsics.m151743i(objM87083n, "fromJson(...)");
        this.settings = (HashMap) objM87083n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: q */
    public static final void m107416q(VoicesAdapter voicesAdapter, ExpandableGroup expandableGroup, Voice voice, CompoundButton compoundButton, boolean z2) {
        if (z2) {
            LanguageVoiceGroup languageVoiceGroup = (LanguageVoiceGroup) expandableGroup;
            voicesAdapter.settings.put(languageVoiceGroup.getLanguage(), voice.getName());
            Preferences preferences = voicesAdapter.prefs;
            String str = null;
            SBKey sBKeyM104992b = SBKey.SETTINGS_VOICES.f112713c.m104992b(Preferences.m104927l(preferences, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null));
            String strM87090v = new Gson().m87090v(voicesAdapter.settings);
            Intrinsics.m151743i(strM87090v, "toJson(...)");
            preferences.m104931C(sBKeyM104992b, strM87090v);
            voicesAdapter.tts.m108538q();
            String language = languageVoiceGroup.getLanguage();
            switch (language.hashCode()) {
                case IronSourceConstants.BN_CALLBACK_RELOAD_ERROR /* 3201 */:
                    if (language.equals(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
                        str = "Smart Book ist die beste Anwendung der Welt";
                    }
                    break;
                case 3241:
                    if (language.equals("en")) {
                        str = "Smart Book is the best application in the world";
                    }
                    break;
                case 3246:
                    if (language.equals("es")) {
                        str = "Smart Book es la mejor aplicación del mundo";
                    }
                    break;
                case 3276:
                    if (language.equals("fr")) {
                        str = "Smart Book est la meilleure application au monde";
                    }
                    break;
                case 3371:
                    if (language.equals("it")) {
                        str = "Smart Book è la migliore applicazione al mondo";
                    }
                    break;
                case 3383:
                    if (language.equals("ja")) {
                        str = "スマートブックは世界で最高のアプリケーションです";
                    }
                    break;
                case 3428:
                    if (language.equals("ko")) {
                        str = "Smart Book 은 세계 최고의 앱입니다";
                    }
                    break;
                case 3580:
                    if (language.equals("pl")) {
                        str = "Smart Book to najlepsza aplikacja na świecie";
                    }
                    break;
                case 3588:
                    if (language.equals("pt")) {
                        str = "Smart Book é a melhor aplicação do mundo";
                    }
                    break;
                case 3651:
                    if (language.equals("ru")) {
                        str = "Smart Book - лучшее приложение в мире";
                    }
                    break;
                case 3710:
                    if (language.equals("tr")) {
                        str = "Akıllı Kitap dünyanın en iyi uygulamasıdır";
                    }
                    break;
                case 3886:
                    if (language.equals("zh")) {
                        str = "智能书是世界上最好的应用程序";
                    }
                    break;
                case 3738161:
                    if (language.equals("zhtw")) {
                        str = "智能书是世界上最好的应用程序";
                    }
                    break;
                case 106984555:
                    if (language.equals("pt_br")) {
                        str = "Smart Book é a melhor aplicação do mundo";
                    }
                    break;
            }
            String str2 = str;
            if (str2 != null) {
                TTS.m108533v(voicesAdapter.tts, str2, languageVoiceGroup.getLanguage(), 0, null, null, 28, null);
            }
            voicesAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo107417j(VoicesChildHolder holder, int flatPosition, final ExpandableGroup group, int childIndex) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(group, "group");
        LanguageVoiceGroup languageVoiceGroup = (LanguageVoiceGroup) group;
        final Voice voice = (Voice) languageVoiceGroup.m119702d().get(childIndex);
        Locale locale = voice.getLocale();
        String displayCountry = voice.getLocale().getDisplayCountry();
        Intrinsics.m151743i(displayCountry, "getDisplayCountry(...)");
        if (displayCountry.length() == 0) {
            String name = voice.getName();
            Intrinsics.m151743i(name, "getName(...)");
            String strJ = StringsKt.m157963J(name, locale.getLanguage() + "-", "", false, 4, null);
            holder.getRadio().setText(strJ + " " + voice.getLocale());
        } else {
            String languageTag = voice.getLocale().toLanguageTag();
            Intrinsics.m151743i(languageTag, "toLanguageTag(...)");
            String strJ2 = StringsKt.m157963J(languageTag, "_", "-", false, 4, null);
            Locale locale2 = Locale.ROOT;
            String lowerCase = strJ2.toLowerCase(locale2);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            String str = lowerCase + "-";
            String name2 = voice.getName();
            Intrinsics.m151743i(name2, "getName(...)");
            String lowerCase2 = name2.toLowerCase(locale2);
            Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
            String strJ3 = StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(lowerCase2, "", "", false, 4, null), str, "", false, 4, null), locale.getLanguage() + "-", "", false, 4, null);
            holder.getRadio().setText(strJ3 + " (" + voice.getLocale().getDisplayCountry() + ")");
        }
        holder.getRadio().setOnCheckedChangeListener(null);
        holder.getRadio().setChecked(Intrinsics.m151739e(this.settings.get(languageVoiceGroup.getLanguage()), voice.getName()));
        holder.getRadio().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.settings.pronunciation.r
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                VoicesAdapter.m107416q(this.f116353a, group, voice, compoundButton, z2);
            }
        });
    }

    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo107418k(VoicesGroupHolder holder, int flatPosition, ExpandableGroup group) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(group, "group");
        holder.m107426i((LanguageVoiceGroup) group, this.languageStorage);
    }

    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public VoicesChildHolder mo107419l(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new VoicesChildHolder(parent);
    }

    @Override // com.thoughtbot.expandablerecyclerview.ExpandableRecyclerViewAdapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public VoicesGroupHolder mo107420m(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new VoicesGroupHolder(parent);
    }
}
