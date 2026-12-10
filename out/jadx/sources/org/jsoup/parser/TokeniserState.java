package org.jsoup.parser;

import com.json.C13832nb;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164429v = characterReader.m164429v();
            if (cM164429v == 0) {
                tokeniser.m164693u(this);
                tokeniser.m164683k(characterReader.m164414g());
            } else {
                if (cM164429v == '&') {
                    tokeniser.m164674a(TokeniserState.CharacterReferenceInData);
                    return;
                }
                if (cM164429v == '<') {
                    tokeniser.m164674a(TokeniserState.TagOpen);
                } else if (cM164429v != 65535) {
                    tokeniser.m164684l(characterReader.m164416i());
                } else {
                    tokeniser.m164686n(new Token.EOF());
                }
            }
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164706n(tokeniser, TokeniserState.Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164429v = characterReader.m164429v();
            if (cM164429v == 0) {
                tokeniser.m164693u(this);
                characterReader.m164410a();
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
            } else {
                if (cM164429v == '&') {
                    tokeniser.m164674a(TokeniserState.CharacterReferenceInRcdata);
                    return;
                }
                if (cM164429v == '<') {
                    tokeniser.m164674a(TokeniserState.RcdataLessthanSign);
                } else if (cM164429v != 65535) {
                    tokeniser.m164684l(characterReader.m164416i());
                } else {
                    tokeniser.m164686n(new Token.EOF());
                }
            }
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164706n(tokeniser, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164708q(tokeniser, characterReader, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164708q(tokeniser, characterReader, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164429v = characterReader.m164429v();
            if (cM164429v == 0) {
                tokeniser.m164693u(this);
                characterReader.m164410a();
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
            } else if (cM164429v != 65535) {
                tokeniser.m164684l(characterReader.m164423p((char) 0));
            } else {
                tokeniser.m164686n(new Token.EOF());
            }
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164429v = characterReader.m164429v();
            if (cM164429v == '!') {
                tokeniser.m164674a(TokeniserState.MarkupDeclarationOpen);
                return;
            }
            if (cM164429v == '/') {
                tokeniser.m164674a(TokeniserState.EndTagOpen);
                return;
            }
            if (cM164429v == '?') {
                tokeniser.m164678f();
                tokeniser.m164696x(TokeniserState.BogusComment);
            } else if (characterReader.m164397J()) {
                tokeniser.m164681i(true);
                tokeniser.m164696x(TokeniserState.TagName);
            } else {
                tokeniser.m164693u(this);
                tokeniser.m164683k('<');
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164430w()) {
                tokeniser.m164691s(this);
                tokeniser.m164684l("</");
                tokeniser.m164696x(TokeniserState.Data);
            } else if (characterReader.m164397J()) {
                tokeniser.m164681i(false);
                tokeniser.m164696x(TokeniserState.TagName);
            } else if (characterReader.m164393F('>')) {
                tokeniser.m164693u(this);
                tokeniser.m164674a(TokeniserState.Data);
            } else {
                tokeniser.m164693u(this);
                tokeniser.m164678f();
                tokeniser.f186828n.m164622w('/');
                tokeniser.m164696x(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.f186825k.m164638C(characterReader.m164422o());
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.f186825k.m164638C(TokeniserState.f186899t0);
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g == '/') {
                    tokeniser.m164696x(TokeniserState.SelfClosingStartTag);
                    return;
                }
                if (cM164414g == '<') {
                    characterReader.m164408W();
                    tokeniser.m164693u(this);
                } else if (cM164414g != '>') {
                    if (cM164414g == 65535) {
                        tokeniser.m164691s(this);
                        tokeniser.m164696x(TokeniserState.Data);
                        return;
                    } else if (cM164414g != '\t' && cM164414g != '\n' && cM164414g != '\f' && cM164414g != '\r') {
                        tokeniser.f186825k.m164637B(cM164414g);
                        return;
                    }
                }
                tokeniser.m164690r();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            tokeniser.m164696x(TokeniserState.BeforeAttributeName);
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164393F('/')) {
                tokeniser.m164682j();
                tokeniser.m164674a(TokeniserState.RCDATAEndTagOpen);
            } else if (!characterReader.m164405S() || !characterReader.m164397J() || tokeniser.m164675b() == null || characterReader.m164428u(tokeniser.m164676c())) {
                tokeniser.m164684l("<");
                tokeniser.m164696x(TokeniserState.Rcdata);
            } else {
                tokeniser.f186825k = tokeniser.m164681i(false).m164645L(tokeniser.m164675b());
                tokeniser.m164690r();
                tokeniser.m164696x(TokeniserState.TagOpen);
            }
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.m164397J()) {
                tokeniser.m164684l("</");
                tokeniser.m164696x(TokeniserState.Rcdata);
            } else {
                tokeniser.m164681i(false);
                tokeniser.f186825k.m164637B(characterReader.m164429v());
                tokeniser.f186822h.append(characterReader.m164429v());
                tokeniser.m164674a(TokeniserState.RCDATAEndTagName);
            }
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        /* JADX INFO: renamed from: r */
        private void m164710r(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.m164684l("</");
            tokeniser.m164685m(tokeniser.f186822h);
            characterReader.m164408W();
            tokeniser.m164696x(TokeniserState.Rcdata);
        }

        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164397J()) {
                String strM164419l = characterReader.m164419l();
                tokeniser.f186825k.m164638C(strM164419l);
                tokeniser.f186822h.append(strM164419l);
                return;
            }
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                if (tokeniser.m164694v()) {
                    tokeniser.m164696x(TokeniserState.BeforeAttributeName);
                    return;
                } else {
                    m164710r(tokeniser, characterReader);
                    return;
                }
            }
            if (cM164414g == '/') {
                if (tokeniser.m164694v()) {
                    tokeniser.m164696x(TokeniserState.SelfClosingStartTag);
                    return;
                } else {
                    m164710r(tokeniser, characterReader);
                    return;
                }
            }
            if (cM164414g != '>') {
                m164710r(tokeniser, characterReader);
            } else if (!tokeniser.m164694v()) {
                m164710r(tokeniser, characterReader);
            } else {
                tokeniser.m164690r();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164393F('/')) {
                tokeniser.m164682j();
                tokeniser.m164674a(TokeniserState.RawtextEndTagOpen);
            } else {
                tokeniser.m164683k('<');
                tokeniser.m164696x(TokeniserState.Rawtext);
            }
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164707p(tokeniser, characterReader, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164705k(tokeniser, characterReader, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '!') {
                tokeniser.m164684l("<!");
                tokeniser.m164696x(TokeniserState.ScriptDataEscapeStart);
                return;
            }
            if (cM164414g == '/') {
                tokeniser.m164682j();
                tokeniser.m164696x(TokeniserState.ScriptDataEndTagOpen);
            } else if (cM164414g != 65535) {
                tokeniser.m164684l("<");
                characterReader.m164408W();
                tokeniser.m164696x(TokeniserState.ScriptData);
            } else {
                tokeniser.m164684l("<");
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164707p(tokeniser, characterReader, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164705k(tokeniser, characterReader, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.m164393F('-')) {
                tokeniser.m164696x(TokeniserState.ScriptData);
            } else {
                tokeniser.m164683k('-');
                tokeniser.m164674a(TokeniserState.ScriptDataEscapeStartDash);
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.m164393F('-')) {
                tokeniser.m164696x(TokeniserState.ScriptData);
            } else {
                tokeniser.m164683k('-');
                tokeniser.m164674a(TokeniserState.ScriptDataEscapedDashDash);
            }
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164430w()) {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            char cM164429v = characterReader.m164429v();
            if (cM164429v == 0) {
                tokeniser.m164693u(this);
                characterReader.m164410a();
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
            } else if (cM164429v == '-') {
                tokeniser.m164683k('-');
                tokeniser.m164674a(TokeniserState.ScriptDataEscapedDash);
            } else if (cM164429v != '<') {
                tokeniser.m164684l(characterReader.m164425r('-', '<', 0));
            } else {
                tokeniser.m164674a(TokeniserState.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164430w()) {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.ScriptDataEscaped);
            } else if (cM164414g == '-') {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataEscapedDashDash);
            } else if (cM164414g == '<') {
                tokeniser.m164696x(TokeniserState.ScriptDataEscapedLessthanSign);
            } else {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164430w()) {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.ScriptDataEscaped);
            } else {
                if (cM164414g == '-') {
                    tokeniser.m164683k(cM164414g);
                    return;
                }
                if (cM164414g == '<') {
                    tokeniser.m164696x(TokeniserState.ScriptDataEscapedLessthanSign);
                } else if (cM164414g != '>') {
                    tokeniser.m164683k(cM164414g);
                    tokeniser.m164696x(TokeniserState.ScriptDataEscaped);
                } else {
                    tokeniser.m164683k(cM164414g);
                    tokeniser.m164696x(TokeniserState.ScriptData);
                }
            }
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164397J()) {
                tokeniser.m164682j();
                tokeniser.f186822h.append(characterReader.m164429v());
                tokeniser.m164684l("<");
                tokeniser.m164683k(characterReader.m164429v());
                tokeniser.m164674a(TokeniserState.ScriptDataDoubleEscapeStart);
                return;
            }
            if (characterReader.m164393F('/')) {
                tokeniser.m164682j();
                tokeniser.m164674a(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                tokeniser.m164683k('<');
                tokeniser.m164696x(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.m164397J()) {
                tokeniser.m164684l("</");
                tokeniser.m164696x(TokeniserState.ScriptDataEscaped);
            } else {
                tokeniser.m164681i(false);
                tokeniser.f186825k.m164637B(characterReader.m164429v());
                tokeniser.f186822h.append(characterReader.m164429v());
                tokeniser.m164674a(TokeniserState.ScriptDataEscapedEndTagName);
            }
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164705k(tokeniser, characterReader, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164704j(tokeniser, characterReader, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164429v = characterReader.m164429v();
            if (cM164429v == 0) {
                tokeniser.m164693u(this);
                characterReader.m164410a();
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
            } else if (cM164429v == '-') {
                tokeniser.m164683k(cM164429v);
                tokeniser.m164674a(TokeniserState.ScriptDataDoubleEscapedDash);
            } else if (cM164429v == '<') {
                tokeniser.m164683k(cM164429v);
                tokeniser.m164674a(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (cM164429v != 65535) {
                tokeniser.m164684l(characterReader.m164425r('-', '<', 0));
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscaped);
            } else if (cM164414g == '-') {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscapedDashDash);
            } else if (cM164414g == '<') {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (cM164414g != 65535) {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscaped);
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscaped);
                return;
            }
            if (cM164414g == '-') {
                tokeniser.m164683k(cM164414g);
                return;
            }
            if (cM164414g == '<') {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (cM164414g == '>') {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptData);
            } else if (cM164414g != 65535) {
                tokeniser.m164683k(cM164414g);
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscaped);
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (!characterReader.m164393F('/')) {
                tokeniser.m164696x(TokeniserState.ScriptDataDoubleEscaped);
                return;
            }
            tokeniser.m164683k('/');
            tokeniser.m164682j();
            tokeniser.m164674a(TokeniserState.ScriptDataDoubleEscapeEnd);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.m164704j(tokeniser, characterReader, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                characterReader.m164408W();
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164646M();
                tokeniser.m164696x(TokeniserState.AttributeName);
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g != '\"' && cM164414g != '\'') {
                    if (cM164414g == '/') {
                        tokeniser.m164696x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (cM164414g == 65535) {
                        tokeniser.m164691s(this);
                        tokeniser.m164696x(TokeniserState.Data);
                        return;
                    }
                    if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r') {
                        return;
                    }
                    switch (cM164414g) {
                        case C13864o6.f102389f /* 60 */:
                            characterReader.m164408W();
                            tokeniser.m164693u(this);
                            break;
                        case '=':
                            break;
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                            break;
                        default:
                            tokeniser.f186825k.m164646M();
                            characterReader.m164408W();
                            tokeniser.m164696x(TokeniserState.AttributeName);
                            return;
                    }
                    tokeniser.m164690r();
                    tokeniser.m164696x(TokeniserState.Data);
                    return;
                }
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164646M();
                tokeniser.f186825k.m164650w(cM164414g, characterReader.m164403P() - 1, characterReader.m164403P());
                tokeniser.m164696x(TokeniserState.AttributeName);
            }
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            int iM164403P = characterReader.m164403P();
            tokeniser.f186825k.m164651x(characterReader.m164426s(TokeniserState.f186895r0), iM164403P, characterReader.m164403P());
            int iM164403P2 = characterReader.m164403P();
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(TokeniserState.AfterAttributeName);
                return;
            }
            if (cM164414g != '\"' && cM164414g != '\'') {
                if (cM164414g == '/') {
                    tokeniser.m164696x(TokeniserState.SelfClosingStartTag);
                    return;
                }
                if (cM164414g == 65535) {
                    tokeniser.m164691s(this);
                    tokeniser.m164696x(TokeniserState.Data);
                    return;
                }
                switch (cM164414g) {
                    case C13864o6.f102389f /* 60 */:
                        break;
                    case '=':
                        tokeniser.m164696x(TokeniserState.BeforeAttributeValue);
                        break;
                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        tokeniser.m164690r();
                        tokeniser.m164696x(TokeniserState.Data);
                        break;
                    default:
                        tokeniser.f186825k.m164650w(cM164414g, iM164403P2, characterReader.m164403P());
                        break;
                }
                return;
            }
            tokeniser.m164693u(this);
            tokeniser.f186825k.m164650w(cM164414g, iM164403P2, characterReader.m164403P());
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164650w(Utf8.REPLACEMENT_CHARACTER, characterReader.m164403P() - 1, characterReader.m164403P());
                tokeniser.m164696x(TokeniserState.AttributeName);
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g != '\"' && cM164414g != '\'') {
                    if (cM164414g == '/') {
                        tokeniser.m164696x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (cM164414g == 65535) {
                        tokeniser.m164691s(this);
                        tokeniser.m164696x(TokeniserState.Data);
                        return;
                    }
                    if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r') {
                        return;
                    }
                    switch (cM164414g) {
                        case C13864o6.f102389f /* 60 */:
                            break;
                        case '=':
                            tokeniser.m164696x(TokeniserState.BeforeAttributeValue);
                            break;
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                            tokeniser.m164690r();
                            tokeniser.m164696x(TokeniserState.Data);
                            break;
                        default:
                            tokeniser.f186825k.m164646M();
                            characterReader.m164408W();
                            tokeniser.m164696x(TokeniserState.AttributeName);
                            break;
                    }
                    return;
                }
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164646M();
                tokeniser.f186825k.m164650w(cM164414g, characterReader.m164403P() - 1, characterReader.m164403P());
                tokeniser.m164696x(TokeniserState.AttributeName);
            }
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164652y(Utf8.REPLACEMENT_CHARACTER, characterReader.m164403P() - 1, characterReader.m164403P());
                tokeniser.m164696x(TokeniserState.AttributeValue_unquoted);
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g == '\"') {
                    tokeniser.m164696x(TokeniserState.AttributeValue_doubleQuoted);
                    return;
                }
                if (cM164414g != '`') {
                    if (cM164414g == 65535) {
                        tokeniser.m164691s(this);
                        tokeniser.m164690r();
                        tokeniser.m164696x(TokeniserState.Data);
                        return;
                    }
                    if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r') {
                        return;
                    }
                    if (cM164414g == '&') {
                        characterReader.m164408W();
                        tokeniser.m164696x(TokeniserState.AttributeValue_unquoted);
                        return;
                    }
                    if (cM164414g == '\'') {
                        tokeniser.m164696x(TokeniserState.AttributeValue_singleQuoted);
                        return;
                    }
                    switch (cM164414g) {
                        case C13864o6.f102389f /* 60 */:
                        case '=':
                            break;
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                            tokeniser.m164693u(this);
                            tokeniser.m164690r();
                            tokeniser.m164696x(TokeniserState.Data);
                            break;
                        default:
                            characterReader.m164408W();
                            tokeniser.m164696x(TokeniserState.AttributeValue_unquoted);
                            break;
                    }
                    return;
                }
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164652y(cM164414g, characterReader.m164403P() - 1, characterReader.m164403P());
                tokeniser.m164696x(TokeniserState.AttributeValue_unquoted);
            }
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            int iM164403P = characterReader.m164403P();
            String strM164415h = characterReader.m164415h(false);
            if (strM164415h.length() > 0) {
                tokeniser.f186825k.m164653z(strM164415h, iM164403P, characterReader.m164403P());
            } else {
                tokeniser.f186825k.m164648Q();
            }
            int iM164403P2 = characterReader.m164403P();
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164652y(Utf8.REPLACEMENT_CHARACTER, iM164403P2, characterReader.m164403P());
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164696x(TokeniserState.AfterAttributeValue_quoted);
                return;
            }
            if (cM164414g != '&') {
                if (cM164414g != 65535) {
                    tokeniser.f186825k.m164652y(cM164414g, iM164403P2, characterReader.m164403P());
                    return;
                } else {
                    tokeniser.m164691s(this);
                    tokeniser.m164696x(TokeniserState.Data);
                    return;
                }
            }
            int[] iArrM164677e = tokeniser.m164677e('\"', true);
            if (iArrM164677e != null) {
                tokeniser.f186825k.m164636A(iArrM164677e, iM164403P2, characterReader.m164403P());
            } else {
                tokeniser.f186825k.m164652y('&', iM164403P2, characterReader.m164403P());
            }
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            int iM164403P = characterReader.m164403P();
            String strM164415h = characterReader.m164415h(true);
            if (strM164415h.length() > 0) {
                tokeniser.f186825k.m164653z(strM164415h, iM164403P, characterReader.m164403P());
            } else {
                tokeniser.f186825k.m164648Q();
            }
            int iM164403P2 = characterReader.m164403P();
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164652y(Utf8.REPLACEMENT_CHARACTER, iM164403P2, characterReader.m164403P());
                return;
            }
            if (cM164414g == 65535) {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != '&') {
                if (cM164414g != '\'') {
                    tokeniser.f186825k.m164652y(cM164414g, iM164403P2, characterReader.m164403P());
                    return;
                } else {
                    tokeniser.m164696x(TokeniserState.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] iArrM164677e = tokeniser.m164677e('\'', true);
            if (iArrM164677e != null) {
                tokeniser.f186825k.m164636A(iArrM164677e, iM164403P2, characterReader.m164403P());
            } else {
                tokeniser.f186825k.m164652y('&', iM164403P2, characterReader.m164403P());
            }
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            int iM164403P = characterReader.m164403P();
            String strM164426s = characterReader.m164426s(TokeniserState.f186897s0);
            if (strM164426s.length() > 0) {
                tokeniser.f186825k.m164653z(strM164426s, iM164403P, characterReader.m164403P());
            }
            int iM164403P2 = characterReader.m164403P();
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164652y(Utf8.REPLACEMENT_CHARACTER, iM164403P2, characterReader.m164403P());
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g != '\"' && cM164414g != '`') {
                    if (cM164414g == 65535) {
                        tokeniser.m164691s(this);
                        tokeniser.m164696x(TokeniserState.Data);
                        return;
                    }
                    if (cM164414g != '\t' && cM164414g != '\n' && cM164414g != '\f' && cM164414g != '\r') {
                        if (cM164414g == '&') {
                            int[] iArrM164677e = tokeniser.m164677e('>', true);
                            if (iArrM164677e != null) {
                                tokeniser.f186825k.m164636A(iArrM164677e, iM164403P2, characterReader.m164403P());
                                return;
                            } else {
                                tokeniser.f186825k.m164652y('&', iM164403P2, characterReader.m164403P());
                                return;
                            }
                        }
                        if (cM164414g != '\'') {
                            switch (cM164414g) {
                                case C13864o6.f102389f /* 60 */:
                                case '=':
                                    break;
                                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                    tokeniser.m164690r();
                                    tokeniser.m164696x(TokeniserState.Data);
                                    break;
                                default:
                                    tokeniser.f186825k.m164652y(cM164414g, iM164403P2, characterReader.m164403P());
                                    break;
                            }
                            return;
                        }
                    }
                }
                tokeniser.m164693u(this);
                tokeniser.f186825k.m164652y(cM164414g, iM164403P2, characterReader.m164403P());
                return;
            }
            tokeniser.m164696x(TokeniserState.BeforeAttributeName);
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(TokeniserState.BeforeAttributeName);
                return;
            }
            if (cM164414g == '/') {
                tokeniser.m164696x(TokeniserState.SelfClosingStartTag);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164690r();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g == 65535) {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
            } else {
                characterReader.m164408W();
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.BeforeAttributeName);
            }
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '>') {
                tokeniser.f186825k.f186787h = true;
                tokeniser.m164690r();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g == 65535) {
                tokeniser.m164691s(this);
                tokeniser.m164696x(TokeniserState.Data);
            } else {
                characterReader.m164408W();
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.BeforeAttributeName);
            }
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.f186828n.m164623x(characterReader.m164423p('>'));
            char cM164429v = characterReader.m164429v();
            if (cM164429v == '>' || cM164429v == 65535) {
                characterReader.m164414g();
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164391D("--")) {
                tokeniser.m164679g();
                tokeniser.m164696x(TokeniserState.CommentStart);
            } else {
                if (characterReader.m164392E("DOCTYPE")) {
                    tokeniser.m164696x(TokeniserState.Doctype);
                    return;
                }
                if (characterReader.m164391D("[CDATA[")) {
                    tokeniser.m164682j();
                    tokeniser.m164696x(TokeniserState.CdataSection);
                } else {
                    tokeniser.m164693u(this);
                    tokeniser.m164678f();
                    tokeniser.m164696x(TokeniserState.BogusComment);
                }
            }
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186828n.m164622w(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.Comment);
                return;
            }
            if (cM164414g == '-') {
                tokeniser.m164696x(TokeniserState.CommentStartDash);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                characterReader.m164408W();
                tokeniser.m164696x(TokeniserState.Comment);
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186828n.m164622w(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.Comment);
                return;
            }
            if (cM164414g == '-') {
                tokeniser.m164696x(TokeniserState.CommentEnd);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                tokeniser.f186828n.m164622w(cM164414g);
                tokeniser.m164696x(TokeniserState.Comment);
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164429v = characterReader.m164429v();
            if (cM164429v == 0) {
                tokeniser.m164693u(this);
                characterReader.m164410a();
                tokeniser.f186828n.m164622w(Utf8.REPLACEMENT_CHARACTER);
            } else if (cM164429v == '-') {
                tokeniser.m164674a(TokeniserState.CommentEndDash);
            } else {
                if (cM164429v != 65535) {
                    tokeniser.f186828n.m164623x(characterReader.m164425r('-', 0));
                    return;
                }
                tokeniser.m164691s(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186828n.m164622w('-').m164622w(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.Comment);
            } else {
                if (cM164414g == '-') {
                    tokeniser.m164696x(TokeniserState.CommentEnd);
                    return;
                }
                if (cM164414g != 65535) {
                    tokeniser.f186828n.m164622w('-').m164622w(cM164414g);
                    tokeniser.m164696x(TokeniserState.Comment);
                } else {
                    tokeniser.m164691s(this);
                    tokeniser.m164688p();
                    tokeniser.m164696x(TokeniserState.Data);
                }
            }
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186828n.m164623x("--").m164622w(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.Comment);
                return;
            }
            if (cM164414g == '!') {
                tokeniser.m164696x(TokeniserState.CommentEndBang);
                return;
            }
            if (cM164414g == '-') {
                tokeniser.f186828n.m164622w('-');
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                tokeniser.f186828n.m164623x("--").m164622w(cM164414g);
                tokeniser.m164696x(TokeniserState.Comment);
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186828n.m164623x("--!").m164622w(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.Comment);
                return;
            }
            if (cM164414g == '-') {
                tokeniser.f186828n.m164623x("--!");
                tokeniser.m164696x(TokeniserState.CommentEndDash);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                tokeniser.f186828n.m164623x("--!").m164622w(cM164414g);
                tokeniser.m164696x(TokeniserState.Comment);
            } else {
                tokeniser.m164691s(this);
                tokeniser.m164688p();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(TokeniserState.BeforeDoctypeName);
                return;
            }
            if (cM164414g != '>') {
                if (cM164414g != 65535) {
                    tokeniser.m164693u(this);
                    tokeniser.m164696x(TokeniserState.BeforeDoctypeName);
                    return;
                }
                tokeniser.m164691s(this);
            }
            tokeniser.m164693u(this);
            tokeniser.m164680h();
            tokeniser.f186827m.f186784j = true;
            tokeniser.m164689q();
            tokeniser.m164696x(TokeniserState.Data);
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164397J()) {
                tokeniser.m164680h();
                tokeniser.m164696x(TokeniserState.DoctypeName);
                return;
            }
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.m164680h();
                tokeniser.f186827m.f186780f.append(Utf8.REPLACEMENT_CHARACTER);
                tokeniser.m164696x(TokeniserState.DoctypeName);
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g == 65535) {
                    tokeniser.m164691s(this);
                    tokeniser.m164680h();
                    tokeniser.f186827m.f186784j = true;
                    tokeniser.m164689q();
                    tokeniser.m164696x(TokeniserState.Data);
                    return;
                }
                if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r') {
                    return;
                }
                tokeniser.m164680h();
                tokeniser.f186827m.f186780f.append(cM164414g);
                tokeniser.m164696x(TokeniserState.DoctypeName);
            }
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164400M()) {
                tokeniser.f186827m.f186780f.append(characterReader.m164419l());
                return;
            }
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186780f.append(Utf8.REPLACEMENT_CHARACTER);
                return;
            }
            if (cM164414g != ' ') {
                if (cM164414g == '>') {
                    tokeniser.m164689q();
                    tokeniser.m164696x(TokeniserState.Data);
                    return;
                }
                if (cM164414g == 65535) {
                    tokeniser.m164691s(this);
                    tokeniser.f186827m.f186784j = true;
                    tokeniser.m164689q();
                    tokeniser.m164696x(TokeniserState.Data);
                    return;
                }
                if (cM164414g != '\t' && cM164414g != '\n' && cM164414g != '\f' && cM164414g != '\r') {
                    tokeniser.f186827m.f186780f.append(cM164414g);
                    return;
                }
            }
            tokeniser.m164696x(TokeniserState.AfterDoctypeName);
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.m164430w()) {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (characterReader.m164395H('\t', '\n', '\r', '\f', ' ')) {
                characterReader.m164410a();
                return;
            }
            if (characterReader.m164393F('>')) {
                tokeniser.m164689q();
                tokeniser.m164674a(TokeniserState.Data);
                return;
            }
            if (characterReader.m164392E("PUBLIC")) {
                tokeniser.f186827m.f186781g = "PUBLIC";
                tokeniser.m164696x(TokeniserState.AfterDoctypePublicKeyword);
            } else if (characterReader.m164392E("SYSTEM")) {
                tokeniser.f186827m.f186781g = "SYSTEM";
                tokeniser.m164696x(TokeniserState.AfterDoctypeSystemKeyword);
            } else {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164674a(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(TokeniserState.BeforeDoctypePublicIdentifier);
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164696x(TokeniserState.BogusDoctype);
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164696x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164696x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164696x(TokeniserState.BogusDoctype);
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186782h.append(Utf8.REPLACEMENT_CHARACTER);
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164696x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.f186827m.f186782h.append(cM164414g);
                return;
            }
            tokeniser.m164691s(this);
            tokeniser.f186827m.f186784j = true;
            tokeniser.m164689q();
            tokeniser.m164696x(TokeniserState.Data);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186782h.append(Utf8.REPLACEMENT_CHARACTER);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164696x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.f186827m.f186782h.append(cM164414g);
                return;
            }
            tokeniser.m164691s(this);
            tokeniser.f186827m.f186784j = true;
            tokeniser.m164689q();
            tokeniser.m164696x(TokeniserState.Data);
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164696x(TokeniserState.BogusDoctype);
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164696x(TokeniserState.BogusDoctype);
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(TokeniserState.BeforeDoctypeSystemIdentifier);
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164696x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164696x(TokeniserState.BogusDoctype);
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186783i.append(Utf8.REPLACEMENT_CHARACTER);
                return;
            }
            if (cM164414g == '\"') {
                tokeniser.m164696x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.f186827m.f186783i.append(cM164414g);
                return;
            }
            tokeniser.m164691s(this);
            tokeniser.f186827m.f186784j = true;
            tokeniser.m164689q();
            tokeniser.m164696x(TokeniserState.Data);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == 0) {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186783i.append(Utf8.REPLACEMENT_CHARACTER);
                return;
            }
            if (cM164414g == '\'') {
                tokeniser.m164696x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164693u(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
                return;
            }
            if (cM164414g != 65535) {
                tokeniser.f186827m.f186783i.append(cM164414g);
                return;
            }
            tokeniser.m164691s(this);
            tokeniser.f186827m.f186784j = true;
            tokeniser.m164689q();
            tokeniser.m164696x(TokeniserState.Data);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                return;
            }
            if (cM164414g == '>') {
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            } else if (cM164414g != 65535) {
                tokeniser.m164693u(this);
                tokeniser.m164696x(TokeniserState.BogusDoctype);
            } else {
                tokeniser.m164691s(this);
                tokeniser.f186827m.f186784j = true;
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '>') {
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            } else {
                if (cM164414g != 65535) {
                    return;
                }
                tokeniser.m164689q();
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        /* JADX INFO: renamed from: m */
        void mo164709m(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.f186822h.append(characterReader.m164424q("]]>"));
            if (characterReader.m164391D("]]>") || characterReader.m164430w()) {
                tokeniser.m164686n(new Token.CData(tokeniser.f186822h.toString()));
                tokeniser.m164696x(TokeniserState.Data);
            }
        }
    };


    /* JADX INFO: renamed from: r0 */
    static final char[] f186895r0 = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', C13832nb.f102278T, '>'};

    /* JADX INFO: renamed from: s0 */
    static final char[] f186897s0 = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', C13832nb.f102278T, '>', '`'};

    /* JADX INFO: renamed from: t0 */
    private static final String f186899t0 = String.valueOf(Utf8.REPLACEMENT_CHARACTER);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static void m164704j(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.m164400M()) {
            String strM164419l = characterReader.m164419l();
            tokeniser.f186822h.append(strM164419l);
            tokeniser.m164684l(strM164419l);
            return;
        }
        char cM164414g = characterReader.m164414g();
        if (cM164414g != '\t' && cM164414g != '\n' && cM164414g != '\f' && cM164414g != '\r' && cM164414g != ' ' && cM164414g != '/' && cM164414g != '>') {
            characterReader.m164408W();
            tokeniser.m164696x(tokeniserState2);
        } else {
            if (tokeniser.f186822h.toString().equals("script")) {
                tokeniser.m164696x(tokeniserState);
            } else {
                tokeniser.m164696x(tokeniserState2);
            }
            tokeniser.m164683k(cM164414g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static void m164705k(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState) {
        if (characterReader.m164400M()) {
            String strM164419l = characterReader.m164419l();
            tokeniser.f186825k.m164638C(strM164419l);
            tokeniser.f186822h.append(strM164419l);
            return;
        }
        if (tokeniser.m164694v() && !characterReader.m164430w()) {
            char cM164414g = characterReader.m164414g();
            if (cM164414g == '\t' || cM164414g == '\n' || cM164414g == '\f' || cM164414g == '\r' || cM164414g == ' ') {
                tokeniser.m164696x(BeforeAttributeName);
                return;
            }
            if (cM164414g == '/') {
                tokeniser.m164696x(SelfClosingStartTag);
                return;
            } else {
                if (cM164414g == '>') {
                    tokeniser.m164690r();
                    tokeniser.m164696x(Data);
                    return;
                }
                tokeniser.f186822h.append(cM164414g);
            }
        }
        tokeniser.m164684l("</");
        tokeniser.m164685m(tokeniser.f186822h);
        tokeniser.m164696x(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static void m164706n(Tokeniser tokeniser, TokeniserState tokeniserState) {
        int[] iArrM164677e = tokeniser.m164677e(null, false);
        if (iArrM164677e == null) {
            tokeniser.m164683k('&');
        } else {
            tokeniser.m164687o(iArrM164677e);
        }
        tokeniser.m164696x(tokeniserState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static void m164707p(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.m164397J()) {
            tokeniser.m164681i(false);
            tokeniser.m164696x(tokeniserState);
        } else {
            tokeniser.m164684l("</");
            tokeniser.m164696x(tokeniserState2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m164708q(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char cM164429v = characterReader.m164429v();
        if (cM164429v == 0) {
            tokeniser.m164693u(tokeniserState);
            characterReader.m164410a();
            tokeniser.m164683k(Utf8.REPLACEMENT_CHARACTER);
        } else if (cM164429v == '<') {
            tokeniser.m164674a(tokeniserState2);
        } else if (cM164429v != 65535) {
            tokeniser.m164684l(characterReader.m164421n());
        } else {
            tokeniser.m164686n(new Token.EOF());
        }
    }

    /* JADX INFO: renamed from: m */
    abstract void mo164709m(Tokeniser tokeniser, CharacterReader characterReader);
}
