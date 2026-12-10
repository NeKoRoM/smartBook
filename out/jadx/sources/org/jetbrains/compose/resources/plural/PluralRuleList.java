package org.jetbrains.compose.resources.plural;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.AsyncCache;
import org.jetbrains.compose.resources.LanguageQualifier;
import org.jetbrains.compose.resources.RegionQualifier;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRuleList;", "", "", "Lorg/jetbrains/compose/resources/plural/PluralRule;", "rules", "<init>", "([Lorg/jetbrains/compose/resources/plural/PluralRule;)V", "", "quantity", "Lorg/jetbrains/compose/resources/plural/PluralCategory;", "c", "(I)Lorg/jetbrains/compose/resources/plural/PluralCategory;", "a", "[Lorg/jetbrains/compose/resources/plural/PluralRule;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PluralRuleList {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final int f186233c = 8;

    /* JADX INFO: renamed from: d */
    private static final AsyncCache f186234d = new AsyncCache();

    /* JADX INFO: renamed from: e */
    private static final PluralRuleList f186235e = new PluralRuleList(new PluralRule[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PluralRule[] rules;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRuleList$Companion;", "", "<init>", "()V", "Lorg/jetbrains/compose/resources/LanguageQualifier;", "languageQualifier", "Lorg/jetbrains/compose/resources/RegionQualifier;", "regionQualifier", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/jetbrains/compose/resources/LanguageQualifier;Lorg/jetbrains/compose/resources/RegionQualifier;)Ljava/lang/String;", "", "cldrPluralRuleListIndex", "Lorg/jetbrains/compose/resources/plural/PluralRuleList;", "c", "(I)Lorg/jetbrains/compose/resources/plural/PluralRuleList;", "e", "(Lorg/jetbrains/compose/resources/LanguageQualifier;Lorg/jetbrains/compose/resources/RegionQualifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cldrLocaleName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/jetbrains/compose/resources/AsyncCache;", "cache", "Lorg/jetbrains/compose/resources/AsyncCache;", "emptyList", "Lorg/jetbrains/compose/resources/plural/PluralRuleList;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final String m163765b(LanguageQualifier languageQualifier, RegionQualifier regionQualifier) {
            String str = languageQualifier.getLanguage() + "_" + regionQualifier.getRegion();
            if (CLDRPluralRuleListsKt.m163730a().containsKey(str)) {
                return str;
            }
            if (CLDRPluralRuleListsKt.m163730a().containsKey(languageQualifier.getLanguage())) {
                return languageQualifier.getLanguage();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final PluralRuleList m163766c(int cldrPluralRuleListIndex) {
            Pair[] pairArr = CLDRPluralRuleListsKt.m163731b()[cldrPluralRuleListIndex];
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(new PluralRule((PluralCategory) pair.m150681e(), (String) pair.m150682f()));
            }
            return new PluralRuleList((PluralRule[]) arrayList.toArray(new PluralRule[0]));
        }

        /* JADX INFO: renamed from: d */
        public final Object m163767d(String str, Continuation continuation) {
            Object obj = CLDRPluralRuleListsKt.m163730a().get(str);
            Intrinsics.m151741g(obj);
            int iIntValue = ((Number) obj).intValue();
            return PluralRuleList.f186234d.m163617c(Boxing.m151437e(iIntValue), new PluralRuleList$Companion$getInstance$3(iIntValue, null), continuation);
        }

        /* JADX INFO: renamed from: e */
        public final Object m163768e(LanguageQualifier languageQualifier, RegionQualifier regionQualifier, Continuation continuation) {
            String strM163765b = m163765b(languageQualifier, regionQualifier);
            return strM163765b == null ? PluralRuleList.f186235e : m163767d(strM163765b, continuation);
        }
    }

    public PluralRuleList(PluralRule[] rules) {
        Intrinsics.m151744j(rules, "rules");
        this.rules = rules;
    }

    /* JADX INFO: renamed from: c */
    public final PluralCategory m163763c(int quantity) {
        for (PluralRule pluralRule : this.rules) {
            if (pluralRule.m163735a(quantity)) {
                return pluralRule.getCategory();
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
