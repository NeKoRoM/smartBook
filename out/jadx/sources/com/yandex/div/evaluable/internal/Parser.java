package com.yandex.div.evaluable.internal;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ#\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001f\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/evaluable/internal/Parser;", "", "<init>", "()V", "Lcom/yandex/div/evaluable/internal/Parser$ParsingState;", "state", "Lcom/yandex/div/evaluable/Evaluable;", "g", "(Lcom/yandex/div/evaluable/internal/Parser$ParsingState;)Lcom/yandex/div/evaluable/Evaluable;", C13832nb.f102296q, "j", "a", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "m", "h", "o", "f", "i", "prefix", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/evaluable/internal/Parser$ParsingState;Lcom/yandex/div/evaluable/Evaluable;)Lcom/yandex/div/evaluable/Evaluable;", "Lcom/yandex/div/evaluable/internal/Token$Function;", "token", "l", "(Lcom/yandex/div/evaluable/internal/Token$Function;Lcom/yandex/div/evaluable/internal/Parser$ParsingState;Lcom/yandex/div/evaluable/Evaluable;)Lcom/yandex/div/evaluable/Evaluable;", "", "Lcom/yandex/div/evaluable/internal/Token;", "tokens", "", "rawExpression", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;Ljava/lang/String;)Lcom/yandex/div/evaluable/Evaluable;", "ParsingState", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class Parser {

    /* JADX INFO: renamed from: a */
    public static final Parser f135336a = new Parser();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014R\"\u0010 \u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/evaluable/internal/Parser$ParsingState;", "", "", "Lcom/yandex/div/evaluable/internal/Token;", "tokens", "", "rawExpr", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "a", "()Lcom/yandex/div/evaluable/internal/Token;", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "", "e", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "Ljava/lang/String;", "c", "I", "getIndex", "setIndex", "(I)V", "index", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final /* data */ class ParsingState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List tokens;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String rawExpr;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int index;

        public ParsingState(List tokens, String rawExpr) {
            Intrinsics.m151744j(tokens, "tokens");
            Intrinsics.m151744j(rawExpr, "rawExpr");
            this.tokens = tokens;
            this.rawExpr = rawExpr;
        }

        /* JADX INFO: renamed from: a */
        public final Token m123035a() {
            return (Token) this.tokens.get(this.index);
        }

        /* JADX INFO: renamed from: b */
        public final int m123036b() {
            int i3 = this.index;
            this.index = i3 + 1;
            return i3;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getRawExpr() {
            return this.rawExpr;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m123038d() {
            return this.index >= this.tokens.size();
        }

        /* JADX INFO: renamed from: e */
        public final boolean m123039e() {
            return !m123038d();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsingState)) {
                return false;
            }
            ParsingState parsingState = (ParsingState) other;
            return Intrinsics.m151739e(this.tokens, parsingState.tokens) && Intrinsics.m151739e(this.rawExpr, parsingState.rawExpr);
        }

        /* JADX INFO: renamed from: f */
        public final Token m123040f() {
            return (Token) this.tokens.get(m123036b());
        }

        public int hashCode() {
            return (this.tokens.hashCode() * 31) + this.rawExpr.hashCode();
        }

        public String toString() {
            return "ParsingState(tokens=" + this.tokens + ", rawExpr=" + this.rawExpr + ')';
        }
    }

    private Parser() {
    }

    /* JADX INFO: renamed from: a */
    private final Evaluable m123020a(ParsingState state) {
        Evaluable evaluableM123024e = m123024e(state);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Binary.Logical.And)) {
            state.m123036b();
            evaluableM123024e = new Evaluable.Binary(Token.Operator.Binary.Logical.And.f135357a, evaluableM123024e, m123024e(state), state.getRawExpr());
        }
        return evaluableM123024e;
    }

    /* JADX INFO: renamed from: b */
    private final Evaluable m123021b(ParsingState state, Evaluable prefix) {
        if (state.m123038d()) {
            throw new EvaluableException("Expression expected", null, 2, null);
        }
        Token tokenM123040f = state.m123040f();
        if (prefix != null && !(tokenM123040f instanceof Token.Function)) {
            throw new EvaluableException("Method expected after .", null, 2, null);
        }
        if (tokenM123040f instanceof Token.Operand.Literal) {
            return new Evaluable.Value((Token.Operand.Literal) tokenM123040f, state.getRawExpr());
        }
        if (tokenM123040f instanceof Token.Operand.Variable) {
            return new Evaluable.Variable(((Token.Operand.Variable) tokenM123040f).getName(), state.getRawExpr(), null);
        }
        if (tokenM123040f instanceof Token.Function) {
            return m123030l((Token.Function) tokenM123040f, state, prefix);
        }
        if (tokenM123040f instanceof Token.Bracket.LeftRound) {
            Evaluable evaluableM123026g = m123026g(state);
            if (state.m123040f() instanceof Token.Bracket.RightRound) {
                return evaluableM123026g;
            }
            throw new EvaluableException("')' expected after expression", null, 2, null);
        }
        if (!(tokenM123040f instanceof Token.StringTemplate.Start)) {
            throw new EvaluableException("Expression expected", null, 2, null);
        }
        ArrayList arrayList = new ArrayList();
        while (state.m123039e() && !(state.m123035a() instanceof Token.StringTemplate.End)) {
            if ((state.m123035a() instanceof Token.StringTemplate.StartOfExpression) || (state.m123035a() instanceof Token.StringTemplate.EndOfExpression)) {
                state.m123036b();
            } else {
                arrayList.add(m123026g(state));
            }
        }
        if (state.m123040f() instanceof Token.StringTemplate.End) {
            return new Evaluable.StringTemplate(arrayList, state.getRawExpr());
        }
        throw new EvaluableException("expected ''' at end of a string template", null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ Evaluable m123022c(Parser parser, ParsingState parsingState, Evaluable evaluable, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            evaluable = null;
        }
        return parser.m123021b(parsingState, evaluable);
    }

    /* JADX INFO: renamed from: d */
    private final Evaluable m123023d(ParsingState state) {
        Evaluable evaluableM123031m = m123031m(state);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Binary.Comparison)) {
            Token tokenM123040f = state.m123040f();
            Evaluable evaluableM123031m2 = m123031m(state);
            Intrinsics.m151742h(tokenM123040f, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Token.Operator.Binary");
            evaluableM123031m = new Evaluable.Binary((Token.Operator.Binary) tokenM123040f, evaluableM123031m, evaluableM123031m2, state.getRawExpr());
        }
        return evaluableM123031m;
    }

    /* JADX INFO: renamed from: e */
    private final Evaluable m123024e(ParsingState state) {
        Evaluable evaluableM123023d = m123023d(state);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Binary.Equality)) {
            Token tokenM123040f = state.m123040f();
            Evaluable evaluableM123023d2 = m123023d(state);
            Intrinsics.m151742h(tokenM123040f, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Token.Operator.Binary");
            evaluableM123023d = new Evaluable.Binary((Token.Operator.Binary) tokenM123040f, evaluableM123023d, evaluableM123023d2, state.getRawExpr());
        }
        return evaluableM123023d;
    }

    /* JADX INFO: renamed from: f */
    private final Evaluable m123025f(ParsingState state) {
        Evaluable evaluableM123028i = m123028i(state);
        if (!state.m123039e() || !(state.m123035a() instanceof Token.Operator.Binary.Power)) {
            return evaluableM123028i;
        }
        state.m123036b();
        return new Evaluable.Binary(Token.Operator.Binary.Power.f135359a, evaluableM123028i, m123033o(state), state.getRawExpr());
    }

    /* JADX INFO: renamed from: g */
    private final Evaluable m123026g(ParsingState state) {
        Evaluable evaluableM123032n = m123032n(state);
        if (!state.m123039e() || !(state.m123035a() instanceof Token.Operator.TernaryIf)) {
            return evaluableM123032n;
        }
        state.m123036b();
        Evaluable evaluableM123026g = m123026g(state);
        if (!(state.m123035a() instanceof Token.Operator.TernaryElse)) {
            throw new EvaluableException("':' expected in ternary-if-else expression", null, 2, null);
        }
        state.m123036b();
        return new Evaluable.Ternary(Token.Operator.TernaryIfElse.f135365a, evaluableM123032n, evaluableM123026g, m123026g(state), state.getRawExpr());
    }

    /* JADX INFO: renamed from: h */
    private final Evaluable m123027h(ParsingState state) {
        Evaluable evaluableM123033o = m123033o(state);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Binary.Factor)) {
            Token tokenM123040f = state.m123040f();
            Intrinsics.m151742h(tokenM123040f, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Token.Operator.Binary");
            evaluableM123033o = new Evaluable.Binary((Token.Operator.Binary) tokenM123040f, evaluableM123033o, m123033o(state), state.getRawExpr());
        }
        return evaluableM123033o;
    }

    /* JADX INFO: renamed from: i */
    private final Evaluable m123028i(ParsingState state) {
        Evaluable evaluableM123022c = m123022c(this, state, null, 2, null);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Dot)) {
            state.m123036b();
            evaluableM123022c = m123021b(state, evaluableM123022c);
        }
        return evaluableM123022c;
    }

    /* JADX INFO: renamed from: j */
    private final Evaluable m123029j(ParsingState state) {
        Evaluable evaluableM123020a = m123020a(state);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Binary.Logical.C19016Or)) {
            state.m123036b();
            evaluableM123020a = new Evaluable.Binary(Token.Operator.Binary.Logical.C19016Or.f135358a, evaluableM123020a, m123020a(state), state.getRawExpr());
        }
        return evaluableM123020a;
    }

    /* JADX INFO: renamed from: l */
    private final Evaluable m123030l(Token.Function token, ParsingState state, Evaluable prefix) {
        if (!(state.m123040f() instanceof Token.Bracket.LeftRound)) {
            throw new EvaluableException("'(' expected after function call", null, 2, null);
        }
        ArrayList arrayList = new ArrayList();
        if (prefix != null) {
            arrayList.add(prefix);
        }
        while (!(state.m123035a() instanceof Token.Bracket.RightRound)) {
            arrayList.add(m123026g(state));
            if (state.m123035a() instanceof Token.Function.ArgumentDelimiter) {
                state.m123036b();
            }
        }
        if (state.m123040f() instanceof Token.Bracket.RightRound) {
            return prefix == null ? new Evaluable.FunctionCall(token, arrayList, state.getRawExpr()) : new Evaluable.MethodCall(token, arrayList, state.getRawExpr());
        }
        throw new EvaluableException("expected ')' after a function call", null, 2, null);
    }

    /* JADX INFO: renamed from: m */
    private final Evaluable m123031m(ParsingState state) {
        Evaluable evaluableM123027h = m123027h(state);
        while (state.m123039e() && (state.m123035a() instanceof Token.Operator.Binary.Sum)) {
            Token tokenM123040f = state.m123040f();
            Intrinsics.m151742h(tokenM123040f, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Token.Operator.Binary");
            evaluableM123027h = new Evaluable.Binary((Token.Operator.Binary) tokenM123040f, evaluableM123027h, m123027h(state), state.getRawExpr());
        }
        return evaluableM123027h;
    }

    /* JADX INFO: renamed from: n */
    private final Evaluable m123032n(ParsingState state) {
        Evaluable evaluableM123029j = m123029j(state);
        if (!state.m123039e() || !(state.m123035a() instanceof Token.Operator.Try)) {
            return evaluableM123029j;
        }
        Token tokenM123040f = state.m123040f();
        Evaluable evaluableM123026g = m123026g(state);
        Intrinsics.m151742h(tokenM123040f, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Token.Operator.Try");
        return new Evaluable.Try((Token.Operator.Try) tokenM123040f, evaluableM123029j, evaluableM123026g, state.getRawExpr());
    }

    /* JADX INFO: renamed from: o */
    private final Evaluable m123033o(ParsingState state) {
        if (!state.m123039e() || !(state.m123035a() instanceof Token.Operator.Unary)) {
            return m123025f(state);
        }
        Token tokenM123040f = state.m123040f();
        Intrinsics.m151742h(tokenM123040f, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Token.Operator");
        return new Evaluable.Unary((Token.Operator) tokenM123040f, m123033o(state), state.getRawExpr());
    }

    /* JADX INFO: renamed from: k */
    public final Evaluable m123034k(List tokens, String rawExpression) {
        Intrinsics.m151744j(tokens, "tokens");
        Intrinsics.m151744j(rawExpression, "rawExpression");
        if (tokens.isEmpty()) {
            throw new EvaluableException("Expression expected", null, 2, null);
        }
        ParsingState parsingState = new ParsingState(tokens, rawExpression);
        Evaluable evaluableM123026g = m123026g(parsingState);
        if (parsingState.m123039e()) {
            throw new EvaluableException("Expression expected", null, 2, null);
        }
        return evaluableM123026g;
    }
}
