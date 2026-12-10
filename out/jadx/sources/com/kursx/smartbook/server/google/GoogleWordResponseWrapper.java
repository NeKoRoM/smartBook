package com.kursx.smartbook.server.google;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR6\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleWordResponseWrapper;", "Lcom/kursx/smartbook/server/google/GoogleResponseWrapper;", "", "word", "json", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/server/google/GoogleWordResponse;", "i", "()Lcom/kursx/smartbook/server/google/GoogleWordResponse;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/server/google/GoogleWordResponse$GoogleWordTranslation;", "Lkotlin/collections/ArrayList;", "translations", "Ljava/util/ArrayList;", "h", "()Ljava/util/ArrayList;", "setTranslations", "(Ljava/util/ArrayList;)V", "Lcom/kursx/smartbook/server/google/GoogleWordDefinitions;", "definitions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setDefinitions", "", "examples", "Ljava/util/List;", "e", "()Ljava/util/List;", "setExamples", "(Ljava/util/List;)V", "similar", "f", "setSimilar", "transcription", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "setTranscription", "(Ljava/lang/String;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleWordResponseWrapper extends GoogleResponseWrapper {

    @SerializedName("definitions")
    @Nullable
    private ArrayList<GoogleWordDefinitions> definitions;

    @SerializedName("examples")
    @Nullable
    private List<String> examples;

    @SerializedName("similar")
    @Nullable
    private List<String> similar;

    @SerializedName("transcription")
    @Nullable
    private String transcription;

    @SerializedName("translations")
    @Nullable
    private ArrayList<GoogleWordResponse.GoogleWordTranslation> translations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleWordResponseWrapper(String word, String json) {
        super(word, json);
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(json, "json");
        m106347i();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ArrayList getDefinitions() {
        return this.definitions;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getExamples() {
        return this.examples;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getSimilar() {
        return this.similar;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ArrayList getTranslations() {
        return this.translations;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0336 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:7:0x001f, B:9:0x002d, B:11:0x0033, B:13:0x0039, B:15:0x003f, B:17:0x0045, B:20:0x0066, B:23:0x0079, B:24:0x008a, B:26:0x0090, B:27:0x00cd, B:29:0x00d3, B:31:0x00f1, B:33:0x00f7, B:34:0x0106, B:36:0x010c, B:37:0x011a, B:38:0x0123, B:40:0x0129, B:42:0x013c, B:46:0x0149, B:47:0x014d, B:49:0x0154, B:51:0x015e, B:52:0x0173, B:53:0x0188, B:55:0x0190, B:57:0x0196, B:58:0x01aa, B:60:0x01b0, B:61:0x01e2, B:63:0x01e8, B:64:0x020d, B:66:0x0213, B:67:0x0221, B:68:0x0225, B:70:0x022a, B:72:0x0232, B:74:0x0238, B:75:0x024e, B:77:0x0254, B:78:0x0274, B:80:0x027a, B:82:0x0282, B:83:0x0285, B:85:0x02a6, B:90:0x02b2, B:92:0x02c7, B:94:0x02dc, B:96:0x02e4, B:98:0x02f2, B:100:0x02f8, B:101:0x0301, B:103:0x0307, B:105:0x0316, B:107:0x031f, B:109:0x0325, B:113:0x0336, B:117:0x0342, B:118:0x034f, B:119:0x0382, B:121:0x038a, B:123:0x0390, B:125:0x0397, B:127:0x039d, B:128:0x03ac, B:130:0x03b2, B:132:0x03c1, B:134:0x03cb, B:136:0x03d1, B:138:0x03d8, B:140:0x03de, B:141:0x03ed, B:143:0x03f3, B:145:0x042c, B:147:0x043c, B:149:0x0443, B:151:0x0449, B:153:0x0450, B:155:0x0456), top: B:160:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0339 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public final GoogleWordResponse m106347i() {
        HashMap map;
        ArrayList arrayList;
        ArrayList arrayList2;
        JsonElement jsonElementM106358c;
        JsonArray jsonArrayM106356a;
        JsonElement jsonElementM106358c2;
        JsonArray jsonArrayM106356a2;
        JsonElement jsonElementM106358c3;
        JsonArray jsonArrayM106356a3;
        JsonArray jsonArrayM106356a4;
        JsonElement jsonElementM87121o;
        JsonArray jsonArrayM87123d;
        Iterator<JsonElement> it;
        ArrayList arrayList3;
        JsonArray jsonArrayM87123d2;
        Iterator<JsonElement> it2;
        String upperCase;
        String strMo87119h;
        List list;
        List listN;
        JsonArray jsonArrayM106356a5;
        JsonElement jsonElementM106358c4;
        JsonArray jsonArrayM87123d3;
        JsonElement jsonElementM87121o2;
        String strMo87119h2;
        if (getResponse() == null) {
            return new GoogleWordResponse(this);
        }
        ArrayList<GoogleWordResponse.GoogleWordTranslation> arrayList4 = new ArrayList<>();
        this.translations = arrayList4;
        JsonArray response = getResponse();
        Intrinsics.m151741g(response);
        int i3 = 0;
        try {
            JsonElement jsonElementM87121o3 = response.m87121o(0);
            Intrinsics.m151743i(jsonElementM87121o3, "get(...)");
            JsonArray jsonArrayM106356a6 = GoogleWordTranslatorKt.m106356a(jsonElementM87121o3);
            if (jsonArrayM106356a6 != null && (jsonElementM106358c4 = GoogleWordTranslatorKt.m106358c(jsonArrayM106356a6, 0)) != null && (jsonArrayM87123d3 = jsonElementM106358c4.m87123d()) != null && (jsonElementM87121o2 = jsonArrayM87123d3.m87121o(0)) != null && (strMo87119h2 = jsonElementM87121o2.mo87119h()) != null) {
                arrayList4.add(new GoogleWordResponse.GoogleWordTranslation(getWord(), null, CollectionsKt.m151033e(new GoogleWordResponse.Variant(strMo87119h2, CollectionsKt.m151042n(), 0))));
            }
            int i4 = 1;
            int i5 = 3;
            int i6 = 2;
            int i7 = 10;
            if (!response.m87121o(1).m87127k()) {
                Iterator<JsonElement> it3 = response.m87121o(1).m87123d().iterator();
                Intrinsics.m151743i(it3, "iterator(...)");
                while (it3.hasNext()) {
                    JsonElement next = it3.next();
                    String strMo87119h3 = next.m87123d().m87121o(i5).mo87119h();
                    Intrinsics.m151743i(strMo87119h3, "getAsString(...)");
                    String strMo87119h4 = next.m87123d().m87121o(i3).mo87119h();
                    JsonArray jsonArrayM87123d4 = next.m87123d().m87121o(i6).m87123d();
                    Intrinsics.m151743i(jsonArrayM87123d4, "getAsJsonArray(...)");
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(jsonArrayM87123d4, i7));
                    Iterator<JsonElement> it4 = jsonArrayM87123d4.iterator();
                    while (it4.hasNext()) {
                        JsonArray jsonArrayM87123d5 = it4.next().m87123d();
                        String strMo87119h5 = jsonArrayM87123d5.m87121o(i3).mo87119h();
                        Intrinsics.m151743i(strMo87119h5, "getAsString(...)");
                        Intrinsics.m151741g(jsonArrayM87123d5);
                        JsonElement jsonElementM106358c5 = GoogleWordTranslatorKt.m106358c(jsonArrayM87123d5, i4);
                        if (jsonElementM106358c5 == null || (jsonArrayM106356a5 = GoogleWordTranslatorKt.m106356a(jsonElementM106358c5)) == null) {
                            listN = null;
                        } else {
                            ArrayList arrayList6 = new ArrayList(CollectionsKt.m151055y(jsonArrayM106356a5, i7));
                            Iterator<JsonElement> it5 = jsonArrayM106356a5.iterator();
                            while (it5.hasNext()) {
                                arrayList6.add(it5.next().mo87119h());
                            }
                            listN = new ArrayList();
                            Iterator it6 = arrayList6.iterator();
                            while (it6.hasNext()) {
                                Object next2 = it6.next();
                                Iterator it7 = it6;
                                if (!Intrinsics.m151739e((String) next2, getWord())) {
                                    listN.add(next2);
                                }
                                it6 = it7;
                            }
                        }
                        if (listN == null) {
                            listN = CollectionsKt.m151042n();
                        }
                        arrayList5.add(new GoogleWordResponse.Variant(strMo87119h5, listN, Integer.valueOf(jsonArrayM87123d5.size() > 5 ? jsonArrayM87123d5.m87121o(5).mo87117b() : 1)));
                        it3 = it3;
                        i3 = 0;
                        i4 = 1;
                        i7 = 10;
                    }
                    arrayList4.add(new GoogleWordResponse.GoogleWordTranslation(strMo87119h3, strMo87119h4, arrayList5));
                    it3 = it3;
                    i3 = 0;
                    i4 = 1;
                    i5 = 3;
                    i6 = 2;
                    i7 = 10;
                }
            }
            JsonElement jsonElementM106358c6 = GoogleWordTranslatorKt.m106358c(response, 11);
            if (jsonElementM106358c6 == null || jsonElementM106358c6.m87127k()) {
                map = null;
            } else {
                map = new HashMap();
                JsonArray jsonArrayM87123d6 = response.m87121o(11).m87123d();
                Intrinsics.m151743i(jsonArrayM87123d6, "getAsJsonArray(...)");
                for (JsonElement jsonElement : jsonArrayM87123d6) {
                    String strMo87119h6 = jsonElement.m87123d().m87121o(0).mo87119h();
                    JsonArray jsonArrayM87123d7 = jsonElement.m87123d().m87121o(1).m87123d();
                    Intrinsics.m151743i(jsonArrayM87123d7, "getAsJsonArray(...)");
                    ArrayList arrayList7 = new ArrayList(CollectionsKt.m151055y(jsonArrayM87123d7, 10));
                    Iterator<JsonElement> it8 = jsonArrayM87123d7.iterator();
                    while (it8.hasNext()) {
                        JsonArray jsonArrayM87123d8 = it8.next().m87123d().m87121o(0).m87123d();
                        Intrinsics.m151743i(jsonArrayM87123d8, "getAsJsonArray(...)");
                        ArrayList arrayList8 = new ArrayList(CollectionsKt.m151055y(jsonArrayM87123d8, 10));
                        Iterator<JsonElement> it9 = jsonArrayM87123d8.iterator();
                        while (it9.hasNext()) {
                            arrayList8.add(it9.next().mo87119h());
                        }
                        arrayList7.add(arrayList8);
                    }
                    map.put(strMo87119h6, arrayList7);
                }
            }
            JsonElement jsonElementM106358c7 = GoogleWordTranslatorKt.m106358c(response, 12);
            if (jsonElementM106358c7 != null && !jsonElementM106358c7.m87127k()) {
                this.definitions = new ArrayList<>();
                JsonArray jsonArrayM87123d9 = response.m87121o(12).m87123d();
                Intrinsics.m151743i(jsonArrayM87123d9, "getAsJsonArray(...)");
                Iterator<JsonElement> it10 = jsonArrayM87123d9.iterator();
                while (it10.hasNext()) {
                    JsonElement next3 = it10.next();
                    ArrayList arrayList9 = new ArrayList();
                    JsonArray jsonArrayM87123d10 = next3.m87123d().m87121o(1).m87123d();
                    Intrinsics.m151743i(jsonArrayM87123d10, "getAsJsonArray(...)");
                    int i8 = 0;
                    for (JsonElement jsonElement2 : jsonArrayM87123d10) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.m151052x();
                        }
                        JsonElement jsonElement3 = jsonElement2;
                        List listE = CollectionsKt.m151033e(jsonElement3.m87123d().m87121o(0).mo87119h());
                        JsonArray jsonArrayM87123d11 = jsonElement3.m87123d();
                        Intrinsics.m151743i(jsonArrayM87123d11, "getAsJsonArray(...)");
                        JsonElement jsonElementM106358c8 = GoogleWordTranslatorKt.m106358c(jsonArrayM87123d11, 2);
                        if (jsonElementM106358c8 != null && jsonElementM106358c8.m87129m()) {
                            listE = CollectionsKt.m151107U0(listE, jsonElement3.m87123d().m87121o(2).mo87119h());
                        }
                        List list2 = (map == null || (list = (List) map.get(next3.m87123d().m87121o(0).mo87119h())) == null) ? null : (List) CollectionsKt.m151154x0(list, i8);
                        JsonArray jsonArrayM87123d12 = jsonElement3.m87123d();
                        Intrinsics.m151743i(jsonArrayM87123d12, "getAsJsonArray(...)");
                        JsonElement jsonElementM106358c9 = GoogleWordTranslatorKt.m106358c(jsonArrayM87123d12, 3);
                        if (jsonElementM106358c9 == null || (jsonArrayM87123d2 = jsonElementM106358c9.m87123d()) == null) {
                            it = it10;
                            arrayList3 = null;
                        } else {
                            arrayList3 = new ArrayList();
                            for (JsonElement jsonElement4 : jsonArrayM87123d2) {
                                Intrinsics.m151741g(jsonElement4);
                                JsonArray jsonArrayM106356a7 = GoogleWordTranslatorKt.m106356a(jsonElement4);
                                if (jsonArrayM106356a7 != null) {
                                    it2 = it10;
                                    JsonElement jsonElementM106358c10 = GoogleWordTranslatorKt.m106358c(jsonArrayM106356a7, 0);
                                    if (jsonElementM106358c10 != null && (strMo87119h = jsonElementM106358c10.mo87119h()) != null) {
                                        upperCase = strMo87119h.toUpperCase(Locale.ROOT);
                                        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
                                    }
                                    if (upperCase != null) {
                                        arrayList3.add(upperCase);
                                    }
                                    it10 = it2;
                                } else {
                                    it2 = it10;
                                }
                                upperCase = null;
                                if (upperCase != null) {
                                    arrayList3.add(upperCase);
                                }
                                it10 = it2;
                            }
                            it = it10;
                        }
                        arrayList9.add(new GoogleWordDefinitions.Definition(listE, list2, arrayList3));
                        i8 = i9;
                        it10 = it;
                    }
                    Iterator<JsonElement> it11 = it10;
                    ArrayList<GoogleWordDefinitions> arrayList10 = this.definitions;
                    Intrinsics.m151741g(arrayList10);
                    String strMo87119h7 = next3.m87123d().m87121o(2).mo87119h();
                    Intrinsics.m151743i(strMo87119h7, "getAsString(...)");
                    String strMo87119h8 = next3.m87123d().m87121o(0).mo87119h();
                    Intrinsics.m151743i(strMo87119h8, "getAsString(...)");
                    arrayList10.add(new GoogleWordDefinitions(strMo87119h7, strMo87119h8, arrayList9));
                    it10 = it11;
                }
            }
            JsonElement jsonElementM106358c11 = GoogleWordTranslatorKt.m106358c(response, 14);
            if (jsonElementM106358c11 == null || (jsonArrayM106356a4 = GoogleWordTranslatorKt.m106356a(jsonElementM106358c11)) == null || (jsonElementM87121o = jsonArrayM106356a4.m87121o(0)) == null || (jsonArrayM87123d = jsonElementM87121o.m87123d()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(CollectionsKt.m151055y(jsonArrayM87123d, 10));
                Iterator<JsonElement> it12 = jsonArrayM87123d.iterator();
                while (it12.hasNext()) {
                    arrayList.add(it12.next().mo87119h());
                }
            }
            this.similar = arrayList;
            JsonElement jsonElementM106358c12 = GoogleWordTranslatorKt.m106358c(response, 13);
            if (jsonElementM106358c12 == null || (jsonArrayM106356a2 = GoogleWordTranslatorKt.m106356a(jsonElementM106358c12)) == null || (jsonElementM106358c3 = GoogleWordTranslatorKt.m106358c(jsonArrayM106356a2, 0)) == null || (jsonArrayM106356a3 = GoogleWordTranslatorKt.m106356a(jsonElementM106358c3)) == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(CollectionsKt.m151055y(jsonArrayM106356a3, 10));
                Iterator<JsonElement> it13 = jsonArrayM106356a3.iterator();
                while (it13.hasNext()) {
                    String strMo87119h9 = it13.next().m87123d().m87121o(0).mo87119h();
                    Intrinsics.m151743i(strMo87119h9, "getAsString(...)");
                    arrayList2.add(StringsKt.m157963J(StringsKt.m157963J(strMo87119h9, "<b>", "", false, 4, null), "</b>", "", false, 4, null));
                }
            }
            this.examples = arrayList2;
            JsonElement jsonElementM87121o4 = response.m87121o(0);
            Intrinsics.m151743i(jsonElementM87121o4, "get(...)");
            JsonArray jsonArrayM106356a8 = GoogleWordTranslatorKt.m106356a(jsonElementM87121o4);
            this.transcription = (jsonArrayM106356a8 == null || (jsonElementM106358c = GoogleWordTranslatorKt.m106358c(jsonArrayM106356a8, 1)) == null || (jsonArrayM106356a = GoogleWordTranslatorKt.m106356a(jsonElementM106358c)) == null || (jsonElementM106358c2 = GoogleWordTranslatorKt.m106358c(jsonArrayM106356a, 3)) == null) ? null : GoogleWordTranslatorKt.m106357b(jsonElementM106358c2);
        } catch (Throwable th) {
            String strM87089u = new Gson().m87089u(response);
            Intrinsics.m151743i(strM87089u, "toJson(...)");
            LoggerKt.m108355b(th, strM87089u);
        }
        return new GoogleWordResponse(this);
    }
}
