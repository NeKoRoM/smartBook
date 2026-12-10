package org.jetbrains.compose.resources.plural;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule;", "", "Lorg/jetbrains/compose/resources/plural/PluralCategory;", "category", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "condition", "<init>", "(Lorg/jetbrains/compose/resources/plural/PluralCategory;Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)V", "", "(Lorg/jetbrains/compose/resources/plural/PluralCategory;Ljava/lang/String;)V", "", C13832nb.f102296q, "", "a", "(I)Z", "Lorg/jetbrains/compose/resources/plural/PluralCategory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/jetbrains/compose/resources/plural/PluralCategory;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "Condition", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class PluralRule {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PluralCategory category;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Condition condition;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000 \f2\u00020\u0001:\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0000H&¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "", "<init>", "()V", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "c", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "other", "a", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)Z", "And", "Companion", "False", "Operand", "Or", "Parser", "Relation", "True", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$And;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$False;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Or;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Relation;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$True;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static abstract class Condition {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: loaded from: classes2.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$And;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", TtmlNode.LEFT, TtmlNode.RIGHT, "<init>", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)V", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "c", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "other", "a", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)Z", "", "toString", "()Ljava/lang/String;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class And extends Condition {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Condition left;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Condition right;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public And(Condition left, Condition right) {
                super(null);
                Intrinsics.m151744j(left, "left");
                Intrinsics.m151744j(right, "right");
                this.left = left;
                this.right = right;
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: a */
            public boolean mo163737a(Condition other) {
                Intrinsics.m151744j(other, "other");
                if (this == other) {
                    return true;
                }
                if (!(other instanceof And)) {
                    return false;
                }
                And and = (And) other;
                return this.left.mo163737a(and.left) && this.right.mo163737a(and.right);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: b */
            public boolean mo163738b(int n2) {
                return this.left.mo163738b(n2) && this.right.mo163738b(n2);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: c */
            public Condition mo163739c() {
                Condition conditionMo163739c = this.left.mo163739c();
                False r2 = False.f186212b;
                if (Intrinsics.m151739e(conditionMo163739c, r2)) {
                    return r2;
                }
                Condition conditionMo163739c2 = this.right.mo163739c();
                True r3 = True.f186231b;
                if (Intrinsics.m151739e(conditionMo163739c, r3)) {
                    return conditionMo163739c2;
                }
                if (Intrinsics.m151739e(conditionMo163739c2, r2)) {
                    return r2;
                }
                return (Intrinsics.m151739e(conditionMo163739c2, r3) || conditionMo163739c.mo163737a(conditionMo163739c2)) ? conditionMo163739c : new And(conditionMo163739c, conditionMo163739c2);
            }

            public String toString() {
                return this.left + " and " + this.right;
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Companion;", "", "<init>", "()V", "", "description", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "a", "(Ljava/lang/String;)Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Condition m163740a(String description) {
                Intrinsics.m151744j(description, "description");
                return new Parser(description).m163759n().mo163739c();
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$False;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "<init>", "()V", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$False;", "other", "a", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)Z", "", "toString", "()Ljava/lang/String;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        private static final class False extends Condition {

            /* JADX INFO: renamed from: b */
            public static final False f186212b = new False();

            private False() {
                super(null);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: a */
            public boolean mo163737a(Condition other) {
                Intrinsics.m151744j(other, "other");
                return Intrinsics.m151739e(this, other);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: b */
            public boolean mo163738b(int n2) {
                return false;
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public False mo163739c() {
                return this;
            }

            public String toString() {
                return "(false)";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Operand;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public enum Operand {
            N,
            I,
            V,
            W,
            F,
            T,
            C;


            /* JADX INFO: renamed from: k */
            private static final /* synthetic */ EnumEntries f186221k = EnumEntriesKt.m151454a(m163742a());
        }

        /* JADX INFO: renamed from: org.jetbrains.compose.resources.plural.PluralRule$Condition$Or */
        /* JADX INFO: loaded from: classes3.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Or;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", TtmlNode.LEFT, TtmlNode.RIGHT, "<init>", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)V", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "c", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "other", "a", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)Z", "", "toString", "()Ljava/lang/String;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class C25797Or extends Condition {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Condition left;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Condition right;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C25797Or(Condition left, Condition right) {
                super(null);
                Intrinsics.m151744j(left, "left");
                Intrinsics.m151744j(right, "right");
                this.left = left;
                this.right = right;
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: a */
            public boolean mo163737a(Condition other) {
                Intrinsics.m151744j(other, "other");
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C25797Or)) {
                    return false;
                }
                C25797Or c25797Or = (C25797Or) other;
                return this.left.mo163737a(c25797Or.left) && this.right.mo163737a(c25797Or.right);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: b */
            public boolean mo163738b(int n2) {
                return this.left.mo163738b(n2) || this.right.mo163738b(n2);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: c */
            public Condition mo163739c() {
                Condition conditionMo163739c = this.left.mo163739c();
                True r2 = True.f186231b;
                if (Intrinsics.m151739e(conditionMo163739c, r2)) {
                    return r2;
                }
                Condition conditionMo163739c2 = this.right.mo163739c();
                False r3 = False.f186212b;
                if (Intrinsics.m151739e(conditionMo163739c, r3)) {
                    return conditionMo163739c2;
                }
                if (Intrinsics.m151739e(conditionMo163739c2, r2)) {
                    return r2;
                }
                return (Intrinsics.m151739e(conditionMo163739c2, r3) || conditionMo163739c.mo163737a(conditionMo163739c2)) ? conditionMo163739c : new C25797Or(conditionMo163739c, conditionMo163739c2);
            }

            public String toString() {
                return this.left + " or " + this.right;
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001eJ\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\bJ\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0016\u0010/\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010.¨\u00060"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Parser;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "", "e", "()Z", "", "m", "()C", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/lang/Void;", "condition", "a", "(Z)V", TtmlNode.TAG_P, "()Ljava/lang/Character;", "o", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "()I", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "h", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "f", C13832nb.f102296q, "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Relation;", "l", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Relation;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Operand;", "j", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Operand;", "i", "()Ljava/lang/Integer;", "g", "Lkotlin/ranges/IntRange;", CampaignEx.JSON_KEY_AD_K, "()Lkotlin/ranges/IntRange;", "Ljava/lang/String;", "I", "currentIdx", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        @SourceDebugExtension
        private static final class Parser {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String description;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private int currentIdx;

            public Parser(String description) {
                Intrinsics.m151744j(description, "description");
                this.description = description;
            }

            /* JADX INFO: renamed from: a */
            private final void m163743a(boolean condition) throws PluralRuleParseException {
                if (condition) {
                    return;
                }
                m163753q();
                throw new KotlinNothingValueException();
            }

            /* JADX INFO: renamed from: b */
            private final char m163744b() throws PluralRuleParseException {
                char cM163751o = m163751o();
                this.currentIdx++;
                return cM163751o;
            }

            /* JADX INFO: renamed from: c */
            private final int m163745c() throws PluralRuleParseException {
                m163743a(Character.isDigit(m163751o()));
                int i3 = this.currentIdx;
                int iCharAt = 0;
                while (i3 < this.description.length() && Character.isDigit(this.description.charAt(i3))) {
                    iCharAt = (iCharAt * 10) + (this.description.charAt(i3) - '0');
                    i3++;
                }
                this.currentIdx = i3;
                return iCharAt;
            }

            /* JADX INFO: renamed from: d */
            private final void m163746d() {
                while (!m163747e() && CharsKt.m157862c(m163750m())) {
                    this.currentIdx++;
                }
            }

            /* JADX INFO: renamed from: e */
            private final boolean m163747e() {
                return this.currentIdx >= this.description.length();
            }

            /* JADX INFO: renamed from: f */
            private final Condition m163748f() throws PluralRuleParseException {
                Condition conditionM163758l = m163758l();
                while (true) {
                    m163746d();
                    Character chM163752p = m163752p();
                    if (chM163752p == null || chM163752p.charValue() != 'a') {
                        break;
                    }
                    m163744b();
                    boolean z2 = false;
                    m163743a(m163744b() == 'n');
                    if (m163744b() == 'd') {
                        z2 = true;
                    }
                    m163743a(z2);
                    conditionM163758l = new And(conditionM163758l, m163758l());
                }
                return conditionM163758l;
            }

            /* JADX INFO: renamed from: h */
            private final Condition m163749h() throws PluralRuleParseException {
                Condition conditionM163748f = m163748f();
                while (true) {
                    m163746d();
                    Character chM163752p = m163752p();
                    if (chM163752p == null || chM163752p.charValue() != 'o') {
                        break;
                    }
                    m163744b();
                    m163743a(m163744b() == 'r');
                    conditionM163748f = new C25797Or(conditionM163748f, m163748f());
                }
                return conditionM163748f;
            }

            /* JADX INFO: renamed from: m */
            private final char m163750m() {
                return this.description.charAt(this.currentIdx);
            }

            /* JADX INFO: renamed from: o */
            private final char m163751o() throws PluralRuleParseException {
                Character chM163752p = m163752p();
                if (chM163752p != null) {
                    return chM163752p.charValue();
                }
                m163753q();
                throw new KotlinNothingValueException();
            }

            /* JADX INFO: renamed from: p */
            private final Character m163752p() {
                return StringsKt.m158081z1(this.description, this.currentIdx);
            }

            /* JADX INFO: renamed from: q */
            private final Void m163753q() throws PluralRuleParseException {
                throw new PluralRuleParseException(this.description, this.currentIdx + 1);
            }

            /* JADX INFO: renamed from: g */
            public final boolean m163754g() throws PluralRuleParseException {
                m163746d();
                char cM163751o = m163751o();
                if (cM163751o == '!') {
                    m163744b();
                    m163743a(m163744b() == '=');
                    return true;
                }
                if (cM163751o == '=') {
                    m163744b();
                    return false;
                }
                m163753q();
                throw new KotlinNothingValueException();
            }

            /* JADX INFO: renamed from: i */
            public final Integer m163755i() throws PluralRuleParseException {
                m163746d();
                if (m163751o() != '%') {
                    return null;
                }
                m163744b();
                m163746d();
                return Integer.valueOf(m163745c());
            }

            /* JADX INFO: renamed from: j */
            public final Operand m163756j() throws PluralRuleParseException {
                m163746d();
                char cM163744b = m163744b();
                if (cM163744b == 'n') {
                    return Operand.N;
                }
                if (cM163744b == 'i') {
                    return Operand.I;
                }
                if (cM163744b == 'f') {
                    return Operand.F;
                }
                if (cM163744b == 't') {
                    return Operand.T;
                }
                if (cM163744b == 'v') {
                    return Operand.V;
                }
                if (cM163744b == 'w') {
                    return Operand.W;
                }
                if (cM163744b == 'c' || cM163744b == 'e') {
                    return Operand.C;
                }
                m163753q();
                throw new KotlinNothingValueException();
            }

            /* JADX INFO: renamed from: k */
            public final IntRange m163757k() throws PluralRuleParseException {
                m163746d();
                int iM163745c = m163745c();
                Character chM163752p = m163752p();
                if (chM163752p == null || chM163752p.charValue() != '.') {
                    return new IntRange(iM163745c, iM163745c);
                }
                m163744b();
                m163743a(m163744b() == '.');
                return new IntRange(iM163745c, m163745c());
            }

            /* JADX INFO: renamed from: l */
            public final Relation m163758l() throws PluralRuleParseException {
                Operand operandM163756j = m163756j();
                Integer numM163755i = m163755i();
                boolean zM163754g = m163754g();
                List listT = CollectionsKt.m151048t(m163757k());
                while (true) {
                    Character chM163752p = m163752p();
                    if (chM163752p == null || chM163752p.charValue() != ',') {
                        break;
                    }
                    m163744b();
                    listT.add(m163757k());
                }
                return new Relation(operandM163756j, numM163755i, zM163754g, (IntRange[]) listT.toArray(new IntRange[0]));
            }

            /* JADX INFO: renamed from: n */
            public final Condition m163759n() throws PluralRuleParseException {
                m163746d();
                if (m163747e()) {
                    return True.f186231b;
                }
                Condition conditionM163749h = m163749h();
                m163746d();
                m163743a(m163747e());
                return conditionM163749h;
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Relation;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Operand;", "operand", "", "operandDivisor", "", "comparisonIsNegated", "", "Lkotlin/ranges/IntRange;", "ranges", "<init>", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Operand;Ljava/lang/Integer;Z[Lkotlin/ranges/IntRange;)V", C13832nb.f102296q, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "c", "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "other", "a", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)Z", "", "toString", "()Ljava/lang/String;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$Operand;", "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "e", "[Lkotlin/ranges/IntRange;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        @SourceDebugExtension
        public static final class Relation extends Condition {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final Operand operand;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer operandDivisor;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final boolean comparisonIsNegated;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            private final IntRange[] ranges;

            /* JADX INFO: loaded from: classes6.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f186230a;

                static {
                    int[] iArr = new int[Operand.values().length];
                    try {
                        iArr[Operand.N.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Operand.I.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f186230a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Relation(Operand operand, Integer num, boolean z2, IntRange[] ranges) {
                super(null);
                Intrinsics.m151744j(operand, "operand");
                Intrinsics.m151744j(ranges, "ranges");
                this.operand = operand;
                this.operandDivisor = num;
                this.comparisonIsNegated = z2;
                this.ranges = ranges;
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: a */
            public boolean mo163737a(Condition other) {
                Intrinsics.m151744j(other, "other");
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Relation)) {
                    return false;
                }
                Operand operand = this.operand;
                Operand operand2 = Operand.N;
                boolean z2 = operand == operand2 || operand == Operand.I;
                Relation relation = (Relation) other;
                Operand operand3 = relation.operand;
                return z2 == (operand3 == operand2 || operand3 == Operand.I) && Intrinsics.m151739e(this.operandDivisor, relation.operandDivisor) && this.comparisonIsNegated == relation.comparisonIsNegated && Arrays.equals(this.ranges, relation.ranges);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: b */
            public boolean mo163738b(int n2) {
                boolean z2;
                int i3 = WhenMappings.f186230a[this.operand.ordinal()];
                int iAbs = (i3 == 1 || i3 == 2) ? Math.abs(n2) : 0;
                Integer num = this.operandDivisor;
                if (num != null) {
                    iAbs %= num.intValue();
                }
                IntRange[] intRangeArr = this.ranges;
                int length = intRangeArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        z2 = false;
                        break;
                    }
                    IntRange intRange = intRangeArr[i4];
                    int first = intRange.getFirst();
                    if (iAbs <= intRange.getLast() && first <= iAbs) {
                        z2 = true;
                        break;
                    }
                    i4++;
                }
                return z2 != this.comparisonIsNegated;
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: c */
            public Condition mo163739c() {
                int i3 = WhenMappings.f186230a[this.operand.ordinal()];
                boolean z2 = true;
                if (i3 == 1 || i3 == 2) {
                    return new Relation(Operand.N, this.operandDivisor, this.comparisonIsNegated, this.ranges);
                }
                IntRange[] intRangeArr = this.ranges;
                int length = intRangeArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        z2 = false;
                        break;
                    }
                    IntRange intRange = intRangeArr[i4];
                    int first = intRange.getFirst();
                    if (intRange.getLast() >= 0 && first <= 0) {
                        break;
                    }
                    i4++;
                }
                return z2 != this.comparisonIsNegated ? True.f186231b : False.f186212b;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                String lowerCase = this.operand.name().toLowerCase(Locale.ROOT);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                sb.append(lowerCase);
                if (this.operandDivisor != null) {
                    sb.append(" % ");
                    sb.append(this.operandDivisor.intValue());
                }
                sb.append(' ');
                if (this.comparisonIsNegated) {
                    sb.append('!');
                }
                sb.append("= ");
                IntRange[] intRangeArr = this.ranges;
                int length = intRangeArr.length;
                boolean z2 = true;
                int i3 = 0;
                while (i3 < length) {
                    IntRange intRange = intRangeArr[i3];
                    if (!z2) {
                        sb.append(',');
                    }
                    sb.append(intRange.getFirst());
                    if (intRange.getFirst() != intRange.getLast()) {
                        sb.append("..");
                        sb.append(intRange.getLast());
                    }
                    i3++;
                    z2 = false;
                }
                String string = sb.toString();
                Intrinsics.m151743i(string, "run(...)");
                return string;
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$True;", "Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;", "<init>", "()V", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/jetbrains/compose/resources/plural/PluralRule$Condition$True;", "other", "a", "(Lorg/jetbrains/compose/resources/plural/PluralRule$Condition;)Z", "", "toString", "()Ljava/lang/String;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        private static final class True extends Condition {

            /* JADX INFO: renamed from: b */
            public static final True f186231b = new True();

            private True() {
                super(null);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: a */
            public boolean mo163737a(Condition other) {
                Intrinsics.m151744j(other, "other");
                return Intrinsics.m151739e(this, other);
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: b */
            public boolean mo163738b(int n2) {
                return true;
            }

            @Override // org.jetbrains.compose.resources.plural.PluralRule.Condition
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public True mo163739c() {
                return this;
            }

            public String toString() {
                return "";
            }
        }

        private Condition() {
        }

        public /* synthetic */ Condition(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo163737a(Condition other);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo163738b(int n2);

        /* JADX INFO: renamed from: c */
        public abstract Condition mo163739c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PluralRule(PluralCategory category, String condition) {
        this(category, Condition.INSTANCE.m163740a(condition));
        Intrinsics.m151744j(category, "category");
        Intrinsics.m151744j(condition, "condition");
    }

    private PluralRule(PluralCategory pluralCategory, Condition condition) {
        this.category = pluralCategory;
        this.condition = condition;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m163735a(int n2) {
        return this.condition.mo163738b(n2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PluralCategory getCategory() {
        return this.category;
    }
}
