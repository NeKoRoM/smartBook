package com.kursx.smartbook.export.anki;

import android.content.Context;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.dto.WordCardKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000 )2\u00020\u0001:\u0001*B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0011j\b\u0012\u0004\u0012\u00020\u0005`\u00122\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010(\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/export/anki/DeckType;", "", "", "", "title", "", "body", "front", "configuration", "<init>", "([Ljava/lang/Integer;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "Landroid/content/Context;", "context", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/kursx/smartbook/shared/dto/WordCard;", "word", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "(Lcom/kursx/smartbook/shared/dto/WordCard;)Ljava/util/ArrayList;", "applicationContext", "", "data", "tags", "language", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/kursx/smartbook/shared/dto/WordCard;", "a", "[Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/String;", "g", "()[Ljava/lang/String;", "c", "i", "h", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "name", "f", "Companion", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DeckType {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final List f109268g = CollectionsKt.m151045q(new DeckType(new Integer[]{Integer.valueOf(R.string.f117629S7), Integer.valueOf(R.string.f117793k5), Integer.valueOf(R.string.f117822n7), Integer.valueOf(R.string.f117858r7), Integer.valueOf(R.string.f117779j0)}, new String[]{"Word", "Part of Speech", "Transcription", "Translation", "Context"}, new String[]{"<h5>{{Part of Speech}}</h5><h1>{{Word}}</h1><h3 style=\"color:#949494\">{{#Transcription}}[{{Transcription}}]{{/Transcription}}</h3><table style=\"margin-left: auto; margin-right: auto;\"><tr><td><a href=\"https://smart-book.net/app\"><img src=\"https://smart-book.net/static/img/smart-book-icon.svg\" style=\"width:44px;height:44px;\"></a></td><td>{{#Tags}}{{hint:Tags}}{{/Tags}}</td></tr></table>"}, new String[]{"{{FrontSide}}\n\n<hr id=answer>\n\n<h2>{{Translation}}</h2><h4 style=\"color:#737373\">{{Context}}</h4>"}), new DeckType(new Integer[]{Integer.valueOf(R.string.f117629S7), Integer.valueOf(R.string.f117793k5), Integer.valueOf(R.string.f117822n7), Integer.valueOf(R.string.f117858r7)}, new String[]{"Word", "Part of Speech", "Transcription", "Translation"}, new String[]{"<h5>{{Part of Speech}}</h5><h1>{{Word}}</h1><h3 style=\"color:#949494\">{{#Transcription}}[{{Transcription}}]{{/Transcription}}</h3><table style=\"margin-left: auto; margin-right: auto;\"><tr><td><a href=\"https://smart-book.net/app\"><img src=\"https://smart-book.net/static/img/smart-book-icon.svg\" style=\"width:44px;height:44px;\"></a></td><td>{{#Tags}}{{hint:Tags}}{{/Tags}}</td></tr></table>"}, new String[]{"{{FrontSide}}\n\n<hr id=answer>\n\n<h2>{{Translation}}</h2>"}), new DeckType(new Integer[]{Integer.valueOf(R.string.f117629S7), Integer.valueOf(R.string.f117793k5), Integer.valueOf(R.string.f117858r7)}, new String[]{"Word", "Part of Speech", "Translation"}, new String[]{"<h5>{{Part of Speech}}</h5><h1>{{Word}}</h1><table style=\"margin-left: auto; margin-right: auto;\"><tr><td><a href=\"https://smart-book.net/app\"><img src=\"https://smart-book.net/static/img/smart-book-icon.svg\" style=\"width:44px;height:44px;\"></a></td><td>{{#Tags}}{{hint:Tags}}{{/Tags}}</td></tr></table>"}, new String[]{"{{FrontSide}}\n\n<hr id=answer>\n\n<h2>{{Translation}}"}), new DeckType(new Integer[]{Integer.valueOf(R.string.f117629S7), Integer.valueOf(R.string.f117858r7)}, new String[]{"Word", "Translation"}, new String[]{"<h1>{{Word}}</h1><table style=\"margin-left: auto; margin-right: auto;\"><tr><td><a href=\"https://smart-book.net/app\"><img src=\"https://smart-book.net/static/img/smart-book-icon.svg\" style=\"width:44px;height:44px;\"></a></td><td>{{#Tags}}{{hint:Tags}}{{/Tags}}</td></tr></table>"}, new String[]{"{{FrontSide}}\n\n<hr id=answer>\n\n<h2>{{Translation}}"}), new DeckType(new Integer[]{Integer.valueOf(R.string.f117629S7), Integer.valueOf(R.string.f117793k5), Integer.valueOf(R.string.f117822n7), Integer.valueOf(R.string.f117858r7), Integer.valueOf(R.string.f117779j0), Integer.valueOf(R.string.f117723d)}, new String[]{"Word", "Part of Speech", "Transcription", "Translation", "Context", "Additional"}, new String[]{"<h6>{{Part of Speech}}</h6><h2>{{Word}}</h2><h4 style=\"color:#949494\">{{#Transcription}}[{{Transcription}}]{{/Transcription}}</h4><table style=\"margin-left: auto; margin-right: auto;\"><tr><td><a href=\"https://smart-book.net/app\"><img src=\"https://smart-book.net/static/img/smart-book-icon.svg\" style=\"width:44px;height:44px;\"></a></td><td>{{#Tags}}{{hint:Tags}}{{/Tags}}</td></tr></table>"}, new String[]{"{{FrontSide}}\n\n<hr id=answer>\n\n<h3>{{Translation}}</h3><h5 style=\"color:#737373\">{{Context}}</h5><h5 style=\"color:#737373\">{{Additional}}</h5>"}));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Integer[] title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String[] body;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String[] front;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String[] configuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/export/anki/DeckType$Companion;", "", "<init>", "()V", "", "Lcom/kursx/smartbook/export/anki/DeckType;", "models", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "WORD", "Ljava/lang/String;", "PART_OF_SPEECH", "TRANSCRIPTION", "TRANSLATION", "CONTEXT", "ADDITIONAL", "TAGS", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m102715a() {
            return DeckType.f109268g;
        }
    }

    public DeckType(Integer[] title, String[] body, String[] front, String[] configuration) {
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(body, "body");
        Intrinsics.m151744j(front, "front");
        Intrinsics.m151744j(configuration, "configuration");
        this.title = title;
        this.body = body;
        this.front = front;
        this.configuration = configuration;
        this.name = ArraysKt.m150946M0(body, "+", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final CharSequence m102706f(WordCard.Translation it) {
        Intrinsics.m151744j(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final CharSequence m102707l(Context context, int i3) {
        String string = context.getString(i3);
        Intrinsics.m151743i(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public final WordCard m102708d(Context applicationContext, List data, List tags, String language) {
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(tags, "tags");
        Intrinsics.m151744j(language, "language");
        int length = this.body.length;
        String str = "";
        String str2 = str;
        String str3 = str2;
        String str4 = str3;
        int iM108734f = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str5 = this.body[i3];
            switch (str5.hashCode()) {
                case -1678783089:
                    if (str5.equals("Context") && (str3 = (String) CollectionsKt.m151154x0(data, i3)) == null) {
                        str3 = "";
                    }
                    break;
                case -172778863:
                    if (str5.equals("Translation") && (str = (String) CollectionsKt.m151154x0(data, i3)) == null) {
                        str = "";
                    }
                    break;
                case 2702122:
                    if (str5.equals("Word") && (str2 = (String) CollectionsKt.m151154x0(data, i3)) == null) {
                        str2 = "";
                    }
                    break;
                case 557198450:
                    if (str5.equals("Transcription") && (str4 = (String) CollectionsKt.m151154x0(data, i3)) == null) {
                        str4 = "";
                    }
                    break;
                case 1090953118:
                    if (str5.equals("Part of Speech")) {
                        StringUtil stringUtil = StringUtil.f107087a;
                        String str6 = (String) CollectionsKt.m151154x0(data, i3);
                        if (str6 == null) {
                            str6 = "";
                        }
                        iM108734f = ExtensionsKt.m108734f(stringUtil, applicationContext, str2, str6);
                    }
                    break;
            }
        }
        WordCard wordCard = new WordCard(str2, language, iM108734f, str4, CollectionsKt.m151033e(new WordCard.Translation(str, str3)));
        List list = tags;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m157995O0((String) it.next(), new String[]{"::"}, false, 0, 6, null));
        }
        wordCard.m108690m(CollectionsKt.m151137o1(SetsKt.m151248k(SetsKt.m151248k(CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList)), "SmartBook"), WordCardKt.m108693a(wordCard, applicationContext))));
        return wordCard;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: e */
    public final ArrayList m102709e(WordCard word) {
        Intrinsics.m151744j(word, "word");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (WordCard.Translation translation : word.getTranslations()) {
            if (translation.getContext().length() > 0) {
                arrayList2.add(translation.getContext());
            }
        }
        for (String str : this.body) {
            switch (str.hashCode()) {
                case -1678783089:
                    if (str.equals("Context")) {
                        arrayList.add(CollectionsKt.m151091E0(arrayList2, ". ", null, null, 0, null, null, 62, null));
                    }
                    break;
                case -172778863:
                    if (str.equals("Translation")) {
                        arrayList.add(CollectionsKt.m151091E0(word.getTranslations(), ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.export.anki.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeckType.m102706f((WordCard.Translation) obj);
                            }
                        }, 30, null));
                    }
                    break;
                case 2702122:
                    if (str.equals("Word")) {
                        String lowerCase = word.getText().toLowerCase(Locale.ROOT);
                        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                        arrayList.add(lowerCase);
                    }
                    break;
                case 62051399:
                    if (str.equals("Additional")) {
                        arrayList.add("");
                    }
                    break;
                case 557198450:
                    if (str.equals("Transcription")) {
                        arrayList.add(word.getTranscription());
                    }
                    break;
                case 1090953118:
                    if (str.equals("Part of Speech")) {
                        arrayList.add(word.m108683d());
                    }
                    break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String[] getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String[] getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String[] getFront() {
        return this.front;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: k */
    public final String m102714k(final Context context) {
        Intrinsics.m151744j(context, "context");
        return ArraysKt.m150946M0(this.title, " + ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.export.anki.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeckType.m102707l(context, ((Integer) obj).intValue());
            }
        }, 30, null);
    }
}
