package org.jetbrains.compose.resources.vector;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import org.jetbrains.compose.resources.vector.xmldom.Element;
import org.jetbrains.compose.resources.vector.xmldom.Node;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lorg/jetbrains/compose/resources/vector/xmldom/Node;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.vector.XmlVectorParserKt$childrenSequence$1", m151441f = "XmlVectorParser.kt", m151442l = {272}, m151443m = "invokeSuspend")
final class XmlVectorParserKt$childrenSequence$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Node>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f186245l;

    /* JADX INFO: renamed from: m */
    int f186246m;

    /* JADX INFO: renamed from: n */
    int f186247n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f186248o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Element f186249p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XmlVectorParserKt$childrenSequence$1(Element element, Continuation continuation) {
        super(2, continuation);
        this.f186249p = element;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        XmlVectorParserKt$childrenSequence$1 xmlVectorParserKt$childrenSequence$1 = new XmlVectorParserKt$childrenSequence$1(this.f186249p, continuation);
        xmlVectorParserKt$childrenSequence$1.f186248o = obj;
        return xmlVectorParserKt$childrenSequence$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((XmlVectorParserKt$childrenSequence$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:12:0x004c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004a -> B:13:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r5.f186247n
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            int r1 = r5.f186246m
            int r3 = r5.f186245l
            java.lang.Object r4 = r5.f186248o
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.m150695b(r6)
            goto L4d
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1f:
            kotlin.ResultKt.m150695b(r6)
            java.lang.Object r6 = r5.f186248o
            kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
            org.jetbrains.compose.resources.vector.xmldom.Element r1 = r5.f186249p
            org.jetbrains.compose.resources.vector.xmldom.NodeList r1 = r1.mo163805g()
            int r1 = r1.getLength()
            r3 = 0
            r4 = r6
        L32:
            if (r3 >= r1) goto L4f
            org.jetbrains.compose.resources.vector.xmldom.Element r6 = r5.f186249p
            org.jetbrains.compose.resources.vector.xmldom.NodeList r6 = r6.mo163805g()
            org.jetbrains.compose.resources.vector.xmldom.Node r6 = r6.mo163807a(r3)
            r5.f186248o = r4
            r5.f186245l = r3
            r5.f186246m = r1
            r5.f186247n = r2
            java.lang.Object r6 = r4.mo157773a(r6, r5)
            if (r6 != r0) goto L4d
            return r0
        L4d:
            int r3 = r3 + r2
            goto L32
        L4f:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jetbrains.compose.resources.vector.XmlVectorParserKt$childrenSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
