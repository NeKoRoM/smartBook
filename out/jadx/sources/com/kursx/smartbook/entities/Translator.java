package com.kursx.smartbook.entities;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/entities/Translator;", "", "", "getId", "()Ljava/lang/String;", "id", "s8", "Companion", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Translator {

    /* JADX INFO: renamed from: s8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f109145a;

    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0012\u0010\u000eR'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00110\u001cj\b\u0012\u0004\u0012\u00020\u0011`\u001d8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u001a\u0010\u000e¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/entities/Translator$Companion;", "", "<init>", "()V", "", "name", "Lcom/kursx/smartbook/entities/Translator;", "a", "(Ljava/lang/String;)Lcom/kursx/smartbook/entities/Translator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lcom/kursx/smartbook/entities/TextTranslator;", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "autoTransition", "", "Lcom/kursx/smartbook/entities/WordTranslator;", "c", "Ljava/util/List;", "g", "()Ljava/util/List;", "dictionaries", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "translators", "e", "aiTextTranslators", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "()Ljava/util/LinkedHashSet;", "aiWordTranslators", "all", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f109145a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Set autoTransition;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final List dictionaries;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final List translators;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final Set aiTextTranslators;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final LinkedHashSet aiWordTranslators;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final Set all;

        static {
            TextTranslator textTranslator = TextTranslator.ChatGpt;
            TextTranslator textTranslator2 = TextTranslator.Claude;
            TextTranslator textTranslator3 = TextTranslator.OpenRouter;
            Set setI = SetsKt.m151246i(textTranslator, textTranslator2, TextTranslator.DeepL, textTranslator3);
            autoTransition = setI;
            List listQ0 = CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(CollectionsKt.m151137o1(WordTranslator.m102636b()), WordTranslator.Meta), WordTranslator.Mistral);
            dictionaries = listQ0;
            List listQ1 = CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(CollectionsKt.m151137o1(TextTranslator.m102626b()), TextTranslator.Meta), TextTranslator.Mistral), TextTranslator.Papago), textTranslator3);
            translators = listQ1;
            aiTextTranslators = SetsKt.m151246i(textTranslator, TextTranslator.Gemini, textTranslator2);
            aiWordTranslators = SetsKt.m151243f(WordTranslator.ChatGpt, WordTranslator.Gemini, WordTranslator.Claude);
            all = SetsKt.m151249l(SetsKt.m151249l(CollectionsKt.m151147t1(listQ0), listQ1), setI);
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Translator m102627a(String name) {
            Intrinsics.m151744j(name, "name");
            Translator translatorM102628b = m102628b(name);
            return translatorM102628b == null ? TextTranslator.Text : translatorM102628b;
        }

        /* JADX INFO: renamed from: b */
        public final Translator m102628b(String name) {
            Object next;
            Iterator it = all.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m151739e(((Translator) next).getId(), name)) {
                    return (Translator) next;
                }
            }
            next = null;
            return (Translator) next;
        }

        /* JADX INFO: renamed from: c */
        public final Set m102629c() {
            return aiTextTranslators;
        }

        /* JADX INFO: renamed from: d */
        public final LinkedHashSet m102630d() {
            return aiWordTranslators;
        }

        /* JADX INFO: renamed from: e */
        public final Set m102631e() {
            return all;
        }

        /* JADX INFO: renamed from: f */
        public final Set m102632f() {
            return autoTransition;
        }

        /* JADX INFO: renamed from: g */
        public final List m102633g() {
            return dictionaries;
        }

        /* JADX INFO: renamed from: h */
        public final List m102634h() {
            return translators;
        }
    }

    String getId();
}
