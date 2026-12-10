package com.kursx.smartbook.offline;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$refreshButtons$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {391, 410, 411}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class OfflineLoaderDialog$refreshButtons$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f111717l;

    /* JADX INFO: renamed from: m */
    Object f111718m;

    /* JADX INFO: renamed from: n */
    Object f111719n;

    /* JADX INFO: renamed from: o */
    Object f111720o;

    /* JADX INFO: renamed from: p */
    Object f111721p;

    /* JADX INFO: renamed from: q */
    Object f111722q;

    /* JADX INFO: renamed from: r */
    Object f111723r;

    /* JADX INFO: renamed from: s */
    Object f111724s;

    /* JADX INFO: renamed from: t */
    int f111725t;

    /* JADX INFO: renamed from: u */
    int f111726u;

    /* JADX INFO: renamed from: v */
    int f111727v;

    /* JADX INFO: renamed from: w */
    private /* synthetic */ Object f111728w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ OfflineLoaderDialog f111729x;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f111730a;

        static {
            int[] iArr = new int[WordTranslator.values().length];
            try {
                iArr[WordTranslator.YandexWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordTranslator.GoogleWord.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordTranslator.Reverso.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f111730a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineLoaderDialog$refreshButtons$1(OfflineLoaderDialog offlineLoaderDialog, Continuation continuation) {
        super(2, continuation);
        this.f111729x = offlineLoaderDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final CharSequence m104352i(OfflineLoaderDialog offlineLoaderDialog, List list, Triple triple) {
        WordTranslator wordTranslator = (WordTranslator) triple.getFirst();
        int iIntValue = ((Number) triple.getThird()).intValue();
        return offlineLoaderDialog.getString(TranslatorExtensionsKt.m110173b(wordTranslator)) + ": " + ((iIntValue * 100) / list.size()) + "%";
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OfflineLoaderDialog$refreshButtons$1 offlineLoaderDialog$refreshButtons$1 = new OfflineLoaderDialog$refreshButtons$1(this.f111729x, continuation);
        offlineLoaderDialog$refreshButtons$1.f111728w = obj;
        return offlineLoaderDialog$refreshButtons$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OfflineLoaderDialog$refreshButtons$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:30:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0129  */
    /* JADX WARN: Code duplicated, block: B:34:0x0155 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0153 -> B:8:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.offline.OfflineLoaderDialog$refreshButtons$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
