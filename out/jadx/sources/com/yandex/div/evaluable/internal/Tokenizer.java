package com.yandex.div.evaluable.internal;

import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.TokenizingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0013\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001:B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J,\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ%\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b'\u0010&J\u0013\u0010)\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b+\u0010*J'\u0010.\u001a\u00020\u000e*\u00020(2\b\b\u0002\u0010,\u001a\u00020(2\b\b\u0002\u0010-\u001a\u00020(H\u0002¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b0\u0010*J\u0013\u00101\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b1\u0010*J\u0013\u00102\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b2\u0010*J\u001b\u00103\u001a\u00020\u000e*\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u00020\u000e*\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u00104J\u0013\u00106\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b6\u0010*J\u0013\u00107\u001a\u00020\u000e*\u00020(H\u0002¢\u0006\u0004\b7\u0010*J\u001b\u00108\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u001e¢\u0006\u0004\b8\u00109\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006;"}, m150671d2 = {"Lcom/yandex/div/evaluable/internal/Tokenizer;", "", "<init>", "()V", "", "input", "", "Lcom/yandex/div/evaluable/internal/Token;", "x", "([C)Ljava/util/List;", "Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;", "state", "", "tokens", "", "isPartOfExpression", "", "u", "(Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;Ljava/util/List;Z)V", "isLiteral", "Lcom/yandex/div/evaluable/internal/Token$Operand$Literal$Str;", "s", "(Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;Z)Ljava/lang/String;", "e", "(Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;Z)Z", "o", "(Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;Ljava/util/List;)Z", "r", "(Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;Ljava/util/List;)V", TtmlNode.TAG_P, "", "identifier", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Ljava/util/List;)Z", "Lcom/yandex/div/evaluable/EvaluableException;", "a", "(Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;)Lcom/yandex/div/evaluable/EvaluableException;", "j", "(Ljava/util/List;)Z", "l", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(C)Z", "i", "previousChar", "nextChar", "g", "(CCC)Z", C13832nb.f102296q, "m", "h", "f", "(CLcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;)Z", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "w", "(Ljava/lang/String;)Ljava/util/List;", "TokenizationState", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class Tokenizer {

    /* JADX INFO: renamed from: a */
    public static final Tokenizer f135375a = new Tokenizer();

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\"\u0010'\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Lcom/yandex/div/evaluable/internal/Tokenizer$TokenizationState;", "", "", "source", "<init>", "([C)V", "", "step", "", CampaignEx.JSON_KEY_AD_K, "(I)C", "", "c", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()C", C14170v8.h.f104147L, "a", "from", "to", "", "j", "(II)Ljava/lang/String;", "h", "count", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "[C", "I", "f", "setIndex", "(I)V", "index", "", "Lcom/yandex/div/evaluable/internal/Token;", "Ljava/util/List;", "g", "()Ljava/util/List;", "tokens", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final /* data */ class TokenizationState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final char[] source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int index;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List tokens;

        public TokenizationState(char[] source) {
            Intrinsics.m151744j(source, "source");
            this.source = source;
            this.tokens = new ArrayList();
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ int m123091e(TokenizationState tokenizationState, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = 1;
            }
            return tokenizationState.m123097d(i3);
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ char m123092i(TokenizationState tokenizationState, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = 1;
            }
            return tokenizationState.m123100h(i3);
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ char m123093l(TokenizationState tokenizationState, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = 1;
            }
            return tokenizationState.m123102k(i3);
        }

        /* JADX INFO: renamed from: a */
        public final char m123094a(int position) {
            if (position >= 0) {
                char[] cArr = this.source;
                if (position < cArr.length) {
                    return cArr[position];
                }
            }
            return (char) 0;
        }

        /* JADX INFO: renamed from: b */
        public final char m123095b() {
            int i3 = this.index;
            char[] cArr = this.source;
            if (i3 >= cArr.length) {
                return (char) 0;
            }
            return cArr[i3];
        }

        /* JADX INFO: renamed from: c */
        public final boolean m123096c() {
            int i3 = this.index;
            if (i3 >= this.source.length) {
                return false;
            }
            int i4 = 0;
            for (int i5 = i3 - 1; i5 > 0 && this.source[i5] == '\\'; i5--) {
                i4++;
            }
            return i4 % 2 == 1;
        }

        /* JADX INFO: renamed from: d */
        public final int m123097d(int count) {
            int i3 = this.index;
            this.index = count + i3;
            return i3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.m151739e(TokenizationState.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.m151742h(other, "null cannot be cast to non-null type com.yandex.div.evaluable.internal.Tokenizer.TokenizationState");
            return Arrays.equals(this.source, ((TokenizationState) other).source);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final List getTokens() {
            return this.tokens;
        }

        /* JADX INFO: renamed from: h */
        public final char m123100h(int step) {
            int i3 = this.index;
            int i4 = i3 + step;
            char[] cArr = this.source;
            if (i4 >= cArr.length) {
                return (char) 0;
            }
            return cArr[i3 + step];
        }

        public int hashCode() {
            return Arrays.hashCode(this.source);
        }

        /* JADX INFO: renamed from: j */
        public final String m123101j(int from, int to) {
            return StringsKt.m157975u(this.source, from, to);
        }

        /* JADX INFO: renamed from: k */
        public final char m123102k(int step) {
            int i3 = this.index;
            if (i3 - step >= 0) {
                return this.source[i3 - step];
            }
            return (char) 0;
        }

        public String toString() {
            return "TokenizationState(source=" + Arrays.toString(this.source) + ')';
        }
    }

    private Tokenizer() {
    }

    /* JADX INFO: renamed from: a */
    private final EvaluableException m123067a(TokenizationState state) {
        return new EvaluableException("Invalid token '" + state.m123095b() + "' at position " + state.getIndex(), null, 2, null);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m123068b(char c3) {
        return ('a' <= c3 && c3 < '{') || ('A' <= c3 && c3 < '[') || c3 == '_';
    }

    /* JADX INFO: renamed from: c */
    private final boolean m123069c(char c3) {
        return c3 == 0;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m123070d(char c3) {
        return c3 == '}';
    }

    /* JADX INFO: renamed from: e */
    private final boolean m123071e(TokenizationState state, boolean isLiteral) {
        return m123069c(state.m123095b()) || m123077k(state.m123095b(), state) || (isLiteral && m123072f(state.m123095b(), state));
    }

    /* JADX INFO: renamed from: f */
    private final boolean m123072f(char c3, TokenizationState tokenizationState) {
        return c3 == '\'' && !tokenizationState.m123096c();
    }

    /* JADX INFO: renamed from: g */
    private final boolean m123073g(char c3, char c4, char c5) {
        boolean zIsDigit;
        if (Character.isDigit(c3)) {
            return true;
        }
        if (c3 == '.') {
            zIsDigit = Character.isDigit(c5);
        } else {
            zIsDigit = !(c3 == 'e' || c3 == 'E') ? !((c3 == '+' || c3 == '-') && ((c4 == 'e' || c4 == 'E') && Character.isDigit(c5))) : !(Character.isDigit(c4) && (Character.isDigit(c5) || c5 == '+' || c5 == '-'));
        }
        return zIsDigit;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m123074h(char c3) {
        return c3 == '.';
    }

    /* JADX INFO: renamed from: i */
    private final boolean m123075i(char c3) {
        return '0' <= c3 && c3 < ':';
    }

    /* JADX INFO: renamed from: j */
    private final boolean m123076j(List tokens) {
        if (tokens.isEmpty() || (CollectionsKt.m151093G0(tokens) instanceof Token.Operator.Unary)) {
            return false;
        }
        return (CollectionsKt.m151093G0(tokens) instanceof Token.Operand) || (CollectionsKt.m151093G0(tokens) instanceof Token.Bracket.RightRound);
    }

    /* JADX INFO: renamed from: k */
    private final boolean m123077k(char c3, TokenizationState tokenizationState) {
        return c3 == '@' && TokenizationState.m123093l(tokenizationState, 0, 1, null) != '\\' && TokenizationState.m123092i(tokenizationState, 0, 1, null) == '{';
    }

    /* JADX INFO: renamed from: l */
    private final boolean m123078l(List tokens) {
        return (m123076j(tokens) || (CollectionsKt.m151095I0(tokens) instanceof Token.Operator.Unary)) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m123079m(char c3) {
        return m123068b(c3) || m123075i(c3);
    }

    /* JADX INFO: renamed from: n */
    private final boolean m123080n(char c3) {
        return c3 == ' ' || c3 == '\t' || c3 == '\r' || c3 == '\n';
    }

    /* JADX INFO: renamed from: o */
    private final boolean m123081o(TokenizationState state, List tokens) {
        Token.Operator operator;
        Token.Operator operator2;
        if (!m123077k(state.m123095b(), state)) {
            return false;
        }
        state.m123097d(2);
        while (!m123069c(state.m123095b()) && state.m123095b() != '}') {
            char cM123095b = state.m123095b();
            if (cM123095b == '?') {
                tokens.add(Token.Operator.TernaryIf.f135364a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == ':') {
                tokens.add(Token.Operator.TernaryElse.f135363a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '+') {
                if (m123078l(tokens)) {
                    operator = Token.Operator.Unary.Plus.f135369a;
                } else {
                    if (!m123076j(tokens)) {
                        throw m123067a(state);
                    }
                    operator = Token.Operator.Binary.Sum.Plus.f135361a;
                }
                tokens.add(operator);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '-') {
                if (m123078l(tokens)) {
                    operator2 = Token.Operator.Unary.Minus.f135367a;
                } else {
                    if (!m123076j(tokens)) {
                        throw m123067a(state);
                    }
                    operator2 = Token.Operator.Binary.Sum.Minus.f135360a;
                }
                tokens.add(operator2);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '*') {
                tokens.add(Token.Operator.Binary.Factor.Multiplication.f135356a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '/') {
                tokens.add(Token.Operator.Binary.Factor.Division.f135354a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '%') {
                tokens.add(Token.Operator.Binary.Factor.Modulo.f135355a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '!') {
                if (TokenizationState.m123092i(state, 0, 1, null) == '=') {
                    tokens.add(Token.Operator.Binary.Equality.NotEqual.f135353a);
                    state.m123097d(2);
                } else if (TokenizationState.m123092i(state, 0, 1, null) == ':') {
                    tokens.add(Token.Operator.Try.f135366a);
                    state.m123097d(2);
                } else {
                    if (!m123078l(tokens)) {
                        throw m123067a(state);
                    }
                    tokens.add(Token.Operator.Unary.Not.f135368a);
                    TokenizationState.m123091e(state, 0, 1, null);
                }
            } else if (cM123095b == '&') {
                if (TokenizationState.m123092i(state, 0, 1, null) != '&') {
                    throw m123067a(state);
                }
                tokens.add(Token.Operator.Binary.Logical.And.f135357a);
                state.m123097d(2);
            } else if (cM123095b == '|') {
                if (TokenizationState.m123092i(state, 0, 1, null) != '|') {
                    throw m123067a(state);
                }
                tokens.add(Token.Operator.Binary.Logical.C19016Or.f135358a);
                state.m123097d(2);
            } else if (cM123095b == '<') {
                if (TokenizationState.m123092i(state, 0, 1, null) == '=') {
                    tokens.add(Token.Operator.Binary.Comparison.LessOrEqual.f135351a);
                    state.m123097d(2);
                } else {
                    tokens.add(Token.Operator.Binary.Comparison.Less.f135350a);
                    TokenizationState.m123091e(state, 0, 1, null);
                }
            } else if (cM123095b == '>') {
                if (TokenizationState.m123092i(state, 0, 1, null) == '=') {
                    tokens.add(Token.Operator.Binary.Comparison.GreaterOrEqual.f135349a);
                    state.m123097d(2);
                } else {
                    tokens.add(Token.Operator.Binary.Comparison.Greater.f135348a);
                    TokenizationState.m123091e(state, 0, 1, null);
                }
            } else if (cM123095b == '=') {
                if (TokenizationState.m123092i(state, 0, 1, null) != '=') {
                    throw m123067a(state);
                }
                tokens.add(Token.Operator.Binary.Equality.Equal.f135352a);
                state.m123097d(2);
            } else if (cM123095b == '(') {
                tokens.add(Token.Bracket.LeftRound.f135340a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == ')') {
                tokens.add(Token.Bracket.RightRound.f135341a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == ',') {
                tokens.add(Token.Function.ArgumentDelimiter.f135343a);
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (cM123095b == '\'') {
                m123088v(this, state, tokens, false, 4, null);
            } else if (m123080n(state.m123095b())) {
                TokenizationState.m123091e(state, 0, 1, null);
            } else if (m123073g(state.m123095b(), TokenizationState.m123093l(state, 0, 1, null), TokenizationState.m123092i(state, 0, 1, null))) {
                m123084r(state, tokens);
            } else if (m123068b(state.m123095b())) {
                m123082p(state, tokens);
            } else {
                if (!m123074h(state.m123095b())) {
                    throw m123067a(state);
                }
                TokenizationState.m123091e(state, 0, 1, null);
                tokens.add(Token.Operator.Dot.f135362a);
            }
        }
        if (m123070d(state.m123095b())) {
            TokenizationState.m123091e(state, 0, 1, null);
            return true;
        }
        throw new TokenizingException("'}' expected at end of expression at " + state.getIndex(), null, 2, null);
    }

    /* JADX INFO: renamed from: p */
    private final void m123082p(TokenizationState state, List tokens) {
        Token.Function function;
        int index = state.getIndex();
        Integer num = null;
        while (true) {
            int index2 = state.getIndex();
            while (m123079m(state.m123095b())) {
                TokenizationState.m123091e(state, 0, 1, null);
            }
            if (m123074h(state.m123095b())) {
                int index3 = state.getIndex() + 1;
                Integer numValueOf = Integer.valueOf(index3);
                TokenizationState.m123091e(state, 0, 1, null);
                if (index3 - index2 <= 1) {
                    throw new EvaluableException("Unexpected token: .", null, 2, null);
                }
                num = numValueOf;
            }
            if (!m123079m(state.m123095b()) && !m123074h(state.m123095b())) {
                int index4 = state.getIndex();
                while (m123080n(state.m123095b())) {
                    TokenizationState.m123091e(state, 0, 1, null);
                }
                if (state.m123095b() == '(') {
                    function = new Token.Function(state.m123101j(num != null ? num.intValue() : index, index4));
                    if (num == null) {
                        tokens.add(function);
                        return;
                    }
                    index4 = num.intValue() - 1;
                } else {
                    function = null;
                }
                String strM123101j = state.m123101j(index, index4);
                Tokenizer tokenizer = f135375a;
                if (!tokenizer.m123083q(strM123101j, tokens)) {
                    if (tokenizer.m123074h(state.m123094a(index4 - 1))) {
                        throw new EvaluableException("Unexpected token: .", null, 2, null);
                    }
                    tokens.add(Token.Operand.Variable.m123060a(Token.Operand.Variable.m123061b(strM123101j)));
                }
                if (function != null) {
                    tokens.add(Token.Operator.Dot.f135362a);
                    tokens.add(function);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private final boolean m123083q(String identifier, List tokens) {
        Token.Operand.Literal.Bool boolM123042a;
        if (Intrinsics.m151739e(identifier, C13781a.f101796g)) {
            boolM123042a = Token.Operand.Literal.Bool.m123042a(Token.Operand.Literal.Bool.m123043b(true));
        } else {
            boolM123042a = Intrinsics.m151739e(identifier, "false") ? Token.Operand.Literal.Bool.m123042a(Token.Operand.Literal.Bool.m123043b(false)) : null;
        }
        if (boolM123042a == null) {
            return false;
        }
        tokens.add(boolM123042a);
        return true;
    }

    /* JADX INFO: renamed from: r */
    private final void m123084r(TokenizationState state, List tokens) {
        String strM123101j;
        String strM123101j2;
        int index = state.getIndex();
        boolean z2 = CollectionsKt.m151095I0(tokens) instanceof Token.Operator.Unary.Minus;
        if (z2) {
            CollectionsKt.m151072Q(tokens);
        }
        do {
            TokenizationState.m123091e(state, 0, 1, null);
        } while (Character.isDigit(state.m123095b()));
        if (state.m123094a(index) != '.' && !m123073g(state.m123095b(), TokenizationState.m123093l(state, 0, 1, null), TokenizationState.m123092i(state, 0, 1, null))) {
            if (z2) {
                strM123101j2 = '-' + state.m123101j(index, state.getIndex());
            } else {
                strM123101j2 = state.m123101j(index, state.getIndex());
            }
            try {
                tokens.add(Token.Operand.Literal.Num.m123048a(Token.Operand.Literal.Num.m123049b(Long.valueOf(Long.parseLong(strM123101j2)))));
                return;
            } catch (Exception unused) {
                throw new EvaluableException("Value " + strM123101j2 + " can't be converted to Integer type.", null, 2, null);
            }
        }
        while (m123073g(state.m123095b(), TokenizationState.m123093l(state, 0, 1, null), TokenizationState.m123092i(state, 0, 1, null))) {
            TokenizationState.m123091e(state, 0, 1, null);
        }
        if (z2) {
            strM123101j = '-' + state.m123101j(index, state.getIndex());
        } else {
            strM123101j = state.m123101j(index, state.getIndex());
        }
        try {
            tokens.add(Token.Operand.Literal.Num.m123048a(Token.Operand.Literal.Num.m123049b(Double.valueOf(Double.parseDouble(strM123101j)))));
        } catch (Exception unused2) {
            throw new EvaluableException("Value " + strM123101j + " can't be converted to Number type.", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: s */
    private final String m123085s(TokenizationState state, boolean isLiteral) {
        int index = state.getIndex();
        while (!m123071e(state, isLiteral)) {
            TokenizationState.m123091e(state, 0, 1, null);
        }
        String strM123018e = LiteralsEscaper.m123018e(LiteralsEscaper.f135334a, state.m123101j(index, state.getIndex()), null, 2, null);
        if (strM123018e.length() > 0) {
            return Token.Operand.Literal.Str.m123055b(strM123018e);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    static /* synthetic */ String m123086t(Tokenizer tokenizer, TokenizationState tokenizationState, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return tokenizer.m123085s(tokenizationState, z2);
    }

    /* JADX INFO: renamed from: u */
    private final void m123087u(TokenizationState state, List tokens, boolean isPartOfExpression) {
        if (isPartOfExpression) {
            TokenizationState.m123091e(state, 0, 1, null);
        }
        ArrayList arrayList = new ArrayList();
        String strM123085s = m123085s(state, isPartOfExpression);
        if (m123069c(state.m123095b())) {
            if (isPartOfExpression) {
                throw new TokenizingException("''' expected at end of string literal at " + state.getIndex(), null, 2, null);
            }
            if (strM123085s != null) {
                tokens.add(Token.Operand.Literal.Str.m123054a(strM123085s));
                return;
            }
            return;
        }
        if (m123072f(state.m123095b(), state)) {
            if (strM123085s == null) {
                strM123085s = Token.Operand.Literal.Str.m123055b("");
            }
            tokens.add(Token.Operand.Literal.Str.m123054a(strM123085s));
            TokenizationState.m123091e(state, 0, 1, null);
            return;
        }
        if (strM123085s != null && m123077k(state.m123095b(), state)) {
            arrayList.add(Token.StringTemplate.Start.f135373a);
            arrayList.add(Token.Operand.Literal.Str.m123054a(strM123085s));
        }
        while (m123077k(state.m123095b(), state)) {
            ArrayList arrayList2 = new ArrayList();
            m123081o(state, arrayList2);
            String strM123086t = m123086t(this, state, false, 2, null);
            if (!isPartOfExpression && arrayList.isEmpty() && strM123086t == null && !m123077k(state.m123095b(), state)) {
                tokens.addAll(arrayList2);
                return;
            }
            if (arrayList.isEmpty()) {
                arrayList.add(Token.StringTemplate.Start.f135373a);
            }
            arrayList.add(Token.StringTemplate.StartOfExpression.f135374a);
            arrayList.addAll(arrayList2);
            arrayList.add(Token.StringTemplate.EndOfExpression.f135372a);
            if (strM123086t != null) {
                arrayList.add(Token.Operand.Literal.Str.m123054a(strM123086t));
            }
        }
        if (isPartOfExpression && !m123072f(state.m123095b(), state)) {
            throw new TokenizingException("''' expected at end of string literal at " + state.getIndex(), null, 2, null);
        }
        if (!arrayList.isEmpty()) {
            tokens.addAll(arrayList);
            tokens.add(Token.StringTemplate.End.f135371a);
        }
        if (isPartOfExpression) {
            TokenizationState.m123091e(state, 0, 1, null);
        }
    }

    /* JADX INFO: renamed from: v */
    static /* synthetic */ void m123088v(Tokenizer tokenizer, TokenizationState tokenizationState, List list, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = true;
        }
        tokenizer.m123087u(tokenizationState, list, z2);
    }

    /* JADX INFO: renamed from: x */
    private final List m123089x(char[] input) {
        TokenizationState tokenizationState = new TokenizationState(input);
        try {
            m123087u(tokenizationState, tokenizationState.getTokens(), false);
            return tokenizationState.getTokens();
        } catch (EvaluableException e3) {
            if (!(e3 instanceof TokenizingException)) {
                throw e3;
            }
            throw new EvaluableException("Error tokenizing '" + StringsKt.m157974t(input) + "'.", e3);
        }
    }

    /* JADX INFO: renamed from: w */
    public final List m123090w(String input) {
        Intrinsics.m151744j(input, "input");
        char[] charArray = input.toCharArray();
        Intrinsics.m151743i(charArray, "this as java.lang.String).toCharArray()");
        return m123089x(charArray);
    }
}
