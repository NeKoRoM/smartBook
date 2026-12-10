package com.yandex.div.evaluable;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.evaluable.internal.Parser;
import com.yandex.div.evaluable.internal.Token;
import com.yandex.div.evaluable.internal.Tokenizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u000f\b&\u0018\u0000 \u00112\u00020\u0001:\u000b\u001d\u001e\u001f !\"#$%&'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH$¢\u0006\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable;", "", "", "rawExpr", "<init>", "(Ljava/lang/String;)V", "", "value", "", "g", "(Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "c", "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Z", "isCacheable", "evalCalled", "", "f", "()Ljava/util/List;", "variables", "Binary", "Companion", "FunctionCall", "Lazy", "MethodCall", "StringTemplate", "Ternary", "Try", "Unary", "Value", "Variable", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public abstract class Evaluable {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String rawExpr;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isCacheable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean evalCalled;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010\u0010R \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006("}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Binary;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary;", "token", TtmlNode.LEFT, TtmlNode.RIGHT, "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Binary;Lcom/yandex/div/evaluable/Evaluable;Lcom/yandex/div/evaluable/Evaluable;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Operator$Binary;", "j", "()Lcom/yandex/div/evaluable/internal/Token$Operator$Binary;", "f", "Lcom/yandex/div/evaluable/Evaluable;", "h", "()Lcom/yandex/div/evaluable/Evaluable;", "g", "i", "Ljava/lang/String;", "getRawExpression", "", "Ljava/util/List;", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Binary extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Operator.Binary token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Evaluable left;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Evaluable right;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Binary(Token.Operator.Binary token, Evaluable left, Evaluable right, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(left, "left");
            Intrinsics.m151744j(right, "right");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.left = left;
            this.right = right;
            this.rawExpression = rawExpression;
            this.variables = CollectionsKt.m151106T0(left.getVariables(), right.getVariables());
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122910e(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Binary)) {
                return false;
            }
            Binary binary = (Binary) other;
            return Intrinsics.m151739e(this.token, binary.token) && Intrinsics.m151739e(this.left, binary.left) && Intrinsics.m151739e(this.right, binary.right) && Intrinsics.m151739e(this.rawExpression, binary.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Evaluable getLeft() {
            return this.left;
        }

        public int hashCode() {
            return (((((this.token.hashCode() * 31) + this.left.hashCode()) * 31) + this.right.hashCode()) * 31) + this.rawExpression.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Evaluable getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Token.Operator.Binary getToken() {
            return this.token;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(this.left);
            sb.append(' ');
            sb.append(this.token);
            sb.append(' ');
            sb.append(this.right);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Companion;", "", "<init>", "()V", "", "expr", "Lcom/yandex/div/evaluable/Evaluable;", "a", "(Ljava/lang/String;)Lcom/yandex/div/evaluable/Evaluable;", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Evaluable m122868a(String expr) {
            Intrinsics.m151744j(expr, "expr");
            return new Lazy(expr);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$FunctionCall;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Function;", "token", "", "arguments", "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Function;Ljava/util/List;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Function;", "i", "()Lcom/yandex/div/evaluable/internal/Token$Function;", "f", "Ljava/util/List;", "h", "()Ljava/util/List;", "g", "Ljava/lang/String;", "getRawExpression", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final /* data */ class FunctionCall extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Function token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final List arguments;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FunctionCall(Token.Function token, List arguments, String rawExpression) {
            Object obj;
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(arguments, "arguments");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.arguments = arguments;
            this.rawExpression = rawExpression;
            List list = arguments;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Evaluable) it.next()).getVariables());
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                while (it2.hasNext()) {
                    next = CollectionsKt.m151106T0((List) next, (List) it2.next());
                }
                obj = next;
            } else {
                obj = null;
            }
            List list2 = (List) obj;
            this.variables = list2 == null ? CollectionsKt.m151042n() : list2;
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122911i(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FunctionCall)) {
                return false;
            }
            FunctionCall functionCall = (FunctionCall) other;
            return Intrinsics.m151739e(this.token, functionCall.token) && Intrinsics.m151739e(this.arguments, functionCall.arguments) && Intrinsics.m151739e(this.rawExpression, functionCall.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final List getArguments() {
            return this.arguments;
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + this.arguments.hashCode()) * 31) + this.rawExpression.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Token.Function getToken() {
            return this.token;
        }

        public String toString() {
            return this.token.getName() + '(' + CollectionsKt.m151091E0(this.arguments, Token.Function.ArgumentDelimiter.f135343a.toString(), null, null, 0, null, null, 62, null) + ')';
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Lazy;", "Lcom/yandex/div/evaluable/Evaluable;", "", "expr", "<init>", "(Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "e", "Ljava/lang/String;", "", "Lcom/yandex/div/evaluable/internal/Token;", "f", "Ljava/util/List;", "tokens", "g", "Lcom/yandex/div/evaluable/Evaluable;", "expression", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Lazy extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String expr;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final List tokens;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private Evaluable expression;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lazy(String expr) {
            super(expr);
            Intrinsics.m151744j(expr, "expr");
            this.expr = expr;
            this.tokens = Tokenizer.f135375a.m123090w(expr);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            if (this.expression == null) {
                this.expression = Parser.f135336a.m123034k(this.tokens, getRawExpr());
            }
            Evaluable evaluable = this.expression;
            Evaluable evaluable2 = null;
            if (evaluable == null) {
                Intrinsics.m151734B("expression");
                evaluable = null;
            }
            Object objM122860c = evaluable.m122860c(evaluator);
            Evaluable evaluable3 = this.expression;
            if (evaluable3 == null) {
                Intrinsics.m151734B("expression");
            } else {
                evaluable2 = evaluable3;
            }
            m122864g(evaluable2.isCacheable);
            return objM122860c;
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f */
        public List getVariables() {
            Evaluable evaluable = this.expression;
            if (evaluable != null) {
                if (evaluable == null) {
                    Intrinsics.m151734B("expression");
                    evaluable = null;
                }
                return evaluable.getVariables();
            }
            List listB0 = CollectionsKt.m151083b0(this.tokens, Token.Operand.Variable.class);
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listB0, 10));
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                arrayList.add(((Token.Operand.Variable) it.next()).getName());
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public String getExpr() {
            return this.expr;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$MethodCall;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Function;", "token", "", "arguments", "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Function;Ljava/util/List;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Function;", "i", "()Lcom/yandex/div/evaluable/internal/Token$Function;", "f", "Ljava/util/List;", "h", "()Ljava/util/List;", "g", "Ljava/lang/String;", "getRawExpression", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final /* data */ class MethodCall extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Function token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final List arguments;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MethodCall(Token.Function token, List arguments, String rawExpression) {
            Object obj;
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(arguments, "arguments");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.arguments = arguments;
            this.rawExpression = rawExpression;
            List list = arguments;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Evaluable) it.next()).getVariables());
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                while (it2.hasNext()) {
                    next = CollectionsKt.m151106T0((List) next, (List) it2.next());
                }
                obj = next;
            } else {
                obj = null;
            }
            List list2 = (List) obj;
            this.variables = list2 == null ? CollectionsKt.m151042n() : list2;
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122912k(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodCall)) {
                return false;
            }
            MethodCall methodCall = (MethodCall) other;
            return Intrinsics.m151739e(this.token, methodCall.token) && Intrinsics.m151739e(this.arguments, methodCall.arguments) && Intrinsics.m151739e(this.rawExpression, methodCall.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final List getArguments() {
            return this.arguments;
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + this.arguments.hashCode()) * 31) + this.rawExpression.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Token.Function getToken() {
            return this.token;
        }

        public String toString() {
            String strE0;
            if (this.arguments.size() > 1) {
                List list = this.arguments;
                strE0 = CollectionsKt.m151091E0(list.subList(1, list.size()), Token.Function.ArgumentDelimiter.f135343a.toString(), null, null, 0, null, null, 62, null);
            } else {
                strE0 = "";
            }
            return CollectionsKt.m151148u0(this.arguments) + '.' + this.token.getName() + '(' + strE0 + ')';
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$StringTemplate;", "Lcom/yandex/div/evaluable/Evaluable;", "", "arguments", "", "rawExpression", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "h", "()Ljava/util/List;", "f", "Ljava/lang/String;", "getRawExpression", "g", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final /* data */ class StringTemplate extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final List arguments;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringTemplate(List arguments, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(arguments, "arguments");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.arguments = arguments;
            this.rawExpression = rawExpression;
            List list = arguments;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Evaluable) it.next()).getVariables());
            }
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it2.next();
            while (it2.hasNext()) {
                next = CollectionsKt.m151106T0((List) next, (List) it2.next());
            }
            this.variables = (List) next;
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122913l(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StringTemplate)) {
                return false;
            }
            StringTemplate stringTemplate = (StringTemplate) other;
            return Intrinsics.m151739e(this.arguments, stringTemplate.arguments) && Intrinsics.m151739e(this.rawExpression, stringTemplate.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final List getArguments() {
            return this.arguments;
        }

        public int hashCode() {
            return (this.arguments.hashCode() * 31) + this.rawExpression.hashCode();
        }

        public String toString() {
            return CollectionsKt.m151091E0(this.arguments, "", null, null, 0, null, null, 62, null);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010\u0011R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b\u001d\u0010(¨\u0006*"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Ternary;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Operator;", "token", "firstExpression", "secondExpression", "thirdExpression", "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Operator;Lcom/yandex/div/evaluable/Evaluable;Lcom/yandex/div/evaluable/Evaluable;Lcom/yandex/div/evaluable/Evaluable;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Operator;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div/evaluable/internal/Token$Operator;", "f", "Lcom/yandex/div/evaluable/Evaluable;", "h", "()Lcom/yandex/div/evaluable/Evaluable;", "g", "i", "j", "Ljava/lang/String;", "getRawExpression", "", "Ljava/util/List;", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Ternary extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Operator token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Evaluable firstExpression;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Evaluable secondExpression;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Evaluable thirdExpression;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ternary(Token.Operator token, Evaluable firstExpression, Evaluable secondExpression, Evaluable thirdExpression, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(firstExpression, "firstExpression");
            Intrinsics.m151744j(secondExpression, "secondExpression");
            Intrinsics.m151744j(thirdExpression, "thirdExpression");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.firstExpression = firstExpression;
            this.secondExpression = secondExpression;
            this.thirdExpression = thirdExpression;
            this.rawExpression = rawExpression;
            this.variables = CollectionsKt.m151106T0(CollectionsKt.m151106T0(firstExpression.getVariables(), secondExpression.getVariables()), thirdExpression.getVariables());
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122914m(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ternary)) {
                return false;
            }
            Ternary ternary = (Ternary) other;
            return Intrinsics.m151739e(this.token, ternary.token) && Intrinsics.m151739e(this.firstExpression, ternary.firstExpression) && Intrinsics.m151739e(this.secondExpression, ternary.secondExpression) && Intrinsics.m151739e(this.thirdExpression, ternary.thirdExpression) && Intrinsics.m151739e(this.rawExpression, ternary.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Evaluable getFirstExpression() {
            return this.firstExpression;
        }

        public int hashCode() {
            return (((((((this.token.hashCode() * 31) + this.firstExpression.hashCode()) * 31) + this.secondExpression.hashCode()) * 31) + this.thirdExpression.hashCode()) * 31) + this.rawExpression.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Evaluable getSecondExpression() {
            return this.secondExpression;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Evaluable getThirdExpression() {
            return this.thirdExpression;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Token.Operator getToken() {
            return this.token;
        }

        public String toString() {
            Token.Operator.TernaryIf ternaryIf = Token.Operator.TernaryIf.f135364a;
            Token.Operator.TernaryElse ternaryElse = Token.Operator.TernaryElse.f135363a;
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(this.firstExpression);
            sb.append(' ');
            sb.append(ternaryIf);
            sb.append(' ');
            sb.append(this.secondExpression);
            sb.append(' ');
            sb.append(ternaryElse);
            sb.append(' ');
            sb.append(this.thirdExpression);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006("}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Try;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Operator$Try;", "token", "tryExpression", "fallbackExpression", "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Operator$Try;Lcom/yandex/div/evaluable/Evaluable;Lcom/yandex/div/evaluable/Evaluable;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Operator$Try;", "getToken", "()Lcom/yandex/div/evaluable/internal/Token$Operator$Try;", "f", "Lcom/yandex/div/evaluable/Evaluable;", "i", "()Lcom/yandex/div/evaluable/Evaluable;", "g", "h", "Ljava/lang/String;", "getRawExpression", "", "Ljava/util/List;", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Try extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Operator.Try token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Evaluable tryExpression;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Evaluable fallbackExpression;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Try(Token.Operator.Try token, Evaluable tryExpression, Evaluable fallbackExpression, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(tryExpression, "tryExpression");
            Intrinsics.m151744j(fallbackExpression, "fallbackExpression");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.tryExpression = tryExpression;
            this.fallbackExpression = fallbackExpression;
            this.rawExpression = rawExpression;
            this.variables = CollectionsKt.m151106T0(tryExpression.getVariables(), fallbackExpression.getVariables());
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122915n(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Try)) {
                return false;
            }
            Try r5 = (Try) other;
            return Intrinsics.m151739e(this.token, r5.token) && Intrinsics.m151739e(this.tryExpression, r5.tryExpression) && Intrinsics.m151739e(this.fallbackExpression, r5.fallbackExpression) && Intrinsics.m151739e(this.rawExpression, r5.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Evaluable getFallbackExpression() {
            return this.fallbackExpression;
        }

        public int hashCode() {
            return (((((this.token.hashCode() * 31) + this.tryExpression.hashCode()) * 31) + this.fallbackExpression.hashCode()) * 31) + this.rawExpression.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Evaluable getTryExpression() {
            return this.tryExpression;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(this.tryExpression);
            sb.append(' ');
            sb.append(this.token);
            sb.append(' ');
            sb.append(this.fallbackExpression);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001b\u0010$¨\u0006&"}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Unary;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Operator;", "token", "expression", "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Operator;Lcom/yandex/div/evaluable/Evaluable;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Operator;", "i", "()Lcom/yandex/div/evaluable/internal/Token$Operator;", "f", "Lcom/yandex/div/evaluable/Evaluable;", "h", "()Lcom/yandex/div/evaluable/Evaluable;", "g", "Ljava/lang/String;", "getRawExpression", "", "Ljava/util/List;", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Unary extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Operator token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Evaluable expression;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unary(Token.Operator token, Evaluable expression, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(expression, "expression");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.expression = expression;
            this.rawExpression = rawExpression;
            this.variables = expression.getVariables();
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122916o(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unary)) {
                return false;
            }
            Unary unary = (Unary) other;
            return Intrinsics.m151739e(this.token, unary.token) && Intrinsics.m151739e(this.expression, unary.expression) && Intrinsics.m151739e(this.rawExpression, unary.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Evaluable getExpression() {
            return this.expression;
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + this.expression.hashCode()) * 31) + this.rawExpression.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Token.Operator getToken() {
            return this.token;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.token);
            sb.append(this.expression);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Value;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Operand$Literal;", "token", "", "rawExpression", "<init>", "(Lcom/yandex/div/evaluable/internal/Token$Operand$Literal;Ljava/lang/String;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/yandex/div/evaluable/internal/Token$Operand$Literal;", "h", "()Lcom/yandex/div/evaluable/internal/Token$Operand$Literal;", "f", "Ljava/lang/String;", "getRawExpression", "", "g", "Ljava/util/List;", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Value extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Token.Operand.Literal token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(Token.Operand.Literal token, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.rawExpression = rawExpression;
            this.variables = CollectionsKt.m151042n();
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122917p(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Value)) {
                return false;
            }
            Value value = (Value) other;
            return Intrinsics.m151739e(this.token, value.token) && Intrinsics.m151739e(this.rawExpression, value.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Token.Operand.Literal getToken() {
            return this.token;
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + this.rawExpression.hashCode();
        }

        public String toString() {
            Token.Operand.Literal literal = this.token;
            if (literal instanceof Token.Operand.Literal.Str) {
                return '\'' + ((Token.Operand.Literal.Str) this.token).getValue() + '\'';
            }
            if (literal instanceof Token.Operand.Literal.Num) {
                return ((Token.Operand.Literal.Num) literal).getValue().toString();
            }
            if (literal instanceof Token.Operand.Literal.Bool) {
                return String.valueOf(((Token.Operand.Literal.Bool) literal).getValue());
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/evaluable/Evaluable$Variable;", "Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Operand$Variable;", "token", "", "rawExpression", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/evaluable/Evaluator;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "h", "f", "getRawExpression", "", "g", "Ljava/util/List;", "()Ljava/util/List;", "variables", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final /* data */ class Variable extends Evaluable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String token;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final List variables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Variable(String token, String rawExpression) {
            super(rawExpression);
            Intrinsics.m151744j(token, "token");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            this.token = token;
            this.rawExpression = rawExpression;
            this.variables = CollectionsKt.m151033e(token);
        }

        public /* synthetic */ Variable(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: d */
        protected Object mo122861d(Evaluator evaluator) {
            Intrinsics.m151744j(evaluator, "evaluator");
            return evaluator.m122918q(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Variable)) {
                return false;
            }
            Variable variable = (Variable) other;
            return Token.Operand.Variable.m123063d(this.token, variable.token) && Intrinsics.m151739e(this.rawExpression, variable.rawExpression);
        }

        @Override // com.yandex.div.evaluable.Evaluable
        /* JADX INFO: renamed from: f, reason: from getter */
        public List getVariables() {
            return this.variables;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            return (Token.Operand.Variable.m123064e(this.token) * 31) + this.rawExpression.hashCode();
        }

        public String toString() {
            return this.token;
        }
    }

    public Evaluable(String rawExpr) {
        Intrinsics.m151744j(rawExpr, "rawExpr");
        this.rawExpr = rawExpr;
        this.isCacheable = true;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsCacheable() {
        return this.isCacheable;
    }

    /* JADX INFO: renamed from: c */
    public final Object m122860c(Evaluator evaluator) {
        Intrinsics.m151744j(evaluator, "evaluator");
        Object objMo122861d = mo122861d(evaluator);
        this.evalCalled = true;
        return objMo122861d;
    }

    /* JADX INFO: renamed from: d */
    protected abstract Object mo122861d(Evaluator evaluator);

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRawExpr() {
        return this.rawExpr;
    }

    /* JADX INFO: renamed from: f */
    public abstract List getVariables();

    /* JADX INFO: renamed from: g */
    public final void m122864g(boolean value) {
        this.isCacheable = this.isCacheable && value;
    }
}
