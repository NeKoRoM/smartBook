package org.jsoup.parser;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;

/* JADX INFO: loaded from: classes4.dex */
enum HtmlTreeBuilderState {
    Initial { // from class: org.jsoup.parser.HtmlTreeBuilderState.1
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                return true;
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
            } else {
                if (!token.m164610n()) {
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.BeforeHtml);
                    return htmlTreeBuilder.mo164506l(token);
                }
                Token.Doctype doctypeM164602c = token.m164602c();
                DocumentType documentType = new DocumentType(htmlTreeBuilder.f186914h.m164554d(doctypeM164602c.m164626w()), doctypeM164602c.m164628y(), doctypeM164602c.m164629z());
                documentType.m164228g0(doctypeM164602c.m164627x());
                htmlTreeBuilder.m164469O().m164273g0(documentType);
                htmlTreeBuilder.m164718i(documentType);
                if (doctypeM164602c.m164625A()) {
                    htmlTreeBuilder.m164469O().m164207w1(Document.QuirksMode.quirks);
                }
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.BeforeHtml);
            }
            return true;
        }
    },
    BeforeHtml { // from class: org.jsoup.parser.HtmlTreeBuilderState.2
        /* JADX INFO: renamed from: m */
        private boolean m164538m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.m164722n("html");
            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.BeforeHead);
            return htmlTreeBuilder.mo164506l(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("html")) {
                htmlTreeBuilder.m164501g0(token.m164604e());
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.BeforeHead);
                return true;
            }
            if ((!token.m164612p() || !StringUtil.m164118d(token.m164603d().m164647N(), Constants.f186719e)) && token.m164612p()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            return m164538m(token, htmlTreeBuilder);
        }
    },
    BeforeHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.3
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("html")) {
                return HtmlTreeBuilderState.InBody.mo164530k(token, htmlTreeBuilder);
            }
            if (token.m164613q() && token.m164604e().m164647N().equals(TtmlNode.TAG_HEAD)) {
                htmlTreeBuilder.m164489Y0(htmlTreeBuilder.m164501g0(token.m164604e()));
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InHead);
                return true;
            }
            if (token.m164612p() && StringUtil.m164118d(token.m164603d().m164647N(), Constants.f186719e)) {
                htmlTreeBuilder.m164722n(TtmlNode.TAG_HEAD);
                return htmlTreeBuilder.mo164506l(token);
            }
            if (token.m164612p()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            htmlTreeBuilder.m164722n(TtmlNode.TAG_HEAD);
            return htmlTreeBuilder.mo164506l(token);
        }
    },
    InHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.4
        /* JADX INFO: renamed from: m */
        private boolean m164540m(Token token, TreeBuilder treeBuilder) {
            treeBuilder.m164721m(TtmlNode.TAG_HEAD);
            return treeBuilder.mo164506l(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            int i3 = C2583025.f186700a[token.f186773b.ordinal()];
            if (i3 == 1) {
                htmlTreeBuilder.m164499f0(token.m164601b());
            } else {
                if (i3 == 2) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                if (i3 == 3) {
                    Token.StartTag startTagM164604e = token.m164604e();
                    String strM164647N = startTagM164604e.m164647N();
                    if (strM164647N.equals("html")) {
                        return HtmlTreeBuilderState.InBody.mo164530k(token, htmlTreeBuilder);
                    }
                    if (StringUtil.m164118d(strM164647N, Constants.f186715a)) {
                        Element elementM164502h0 = htmlTreeBuilder.m164502h0(startTagM164604e);
                        if (strM164647N.equals("base") && elementM164502h0.m164358u("href")) {
                            htmlTreeBuilder.m164519x0(elementM164502h0);
                        }
                    } else if (strM164647N.equals("meta")) {
                        htmlTreeBuilder.m164502h0(startTagM164604e);
                    } else if (strM164647N.equals("title")) {
                        HtmlTreeBuilderState.m164528i(startTagM164604e, htmlTreeBuilder);
                    } else if (StringUtil.m164118d(strM164647N, Constants.f186716b)) {
                        HtmlTreeBuilderState.m164527g(startTagM164604e, htmlTreeBuilder);
                    } else if (strM164647N.equals("noscript")) {
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InHeadNoscript);
                    } else if (strM164647N.equals("script")) {
                        htmlTreeBuilder.f186909c.m164696x(TokeniserState.ScriptData);
                        htmlTreeBuilder.m164517w0();
                        htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.Text);
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                    } else {
                        if (strM164647N.equals(TtmlNode.TAG_HEAD)) {
                            htmlTreeBuilder.m164453G(this);
                            return false;
                        }
                        if (!strM164647N.equals("template")) {
                            return m164540m(token, htmlTreeBuilder);
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        htmlTreeBuilder.m164507l0();
                        htmlTreeBuilder.m164455H(false);
                        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTemplate;
                        htmlTreeBuilder.m164493b1(htmlTreeBuilderState);
                        htmlTreeBuilder.m164462K0(htmlTreeBuilderState);
                    }
                } else {
                    if (i3 != 4) {
                        return m164540m(token, htmlTreeBuilder);
                    }
                    String strM164647N2 = token.m164603d().m164647N();
                    if (strM164647N2.equals(TtmlNode.TAG_HEAD)) {
                        htmlTreeBuilder.m164720k();
                        htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.AfterHead);
                    } else {
                        if (StringUtil.m164118d(strM164647N2, Constants.f186717c)) {
                            return m164540m(token, htmlTreeBuilder);
                        }
                        if (!strM164647N2.equals("template")) {
                            htmlTreeBuilder.m164453G(this);
                            return false;
                        }
                        if (htmlTreeBuilder.m164520y0(strM164647N2)) {
                            htmlTreeBuilder.m164463L(true);
                            if (!htmlTreeBuilder.m164713b(strM164647N2)) {
                                htmlTreeBuilder.m164453G(this);
                            }
                            htmlTreeBuilder.m164449D0(strM164647N2);
                            htmlTreeBuilder.m164518x();
                            htmlTreeBuilder.m164454G0();
                            htmlTreeBuilder.m164481U0();
                        } else {
                            htmlTreeBuilder.m164453G(this);
                        }
                    }
                }
            }
            return true;
        }
    },
    InHeadNoscript { // from class: org.jsoup.parser.HtmlTreeBuilderState.5
        /* JADX INFO: renamed from: m */
        private boolean m164541m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.m164453G(this);
            htmlTreeBuilder.m164496d0(new Token.Character().m164619x(token.toString()));
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return true;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("html")) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.m164612p() && token.m164603d().m164647N().equals("noscript")) {
                htmlTreeBuilder.m164720k();
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InHead);
                return true;
            }
            if (HtmlTreeBuilderState.m164529j(token) || token.m164609m() || (token.m164613q() && StringUtil.m164118d(token.m164604e().m164647N(), Constants.f186720f))) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
            }
            if (token.m164612p() && token.m164603d().m164647N().equals(TtmlNode.TAG_BR)) {
                return m164541m(token, htmlTreeBuilder);
            }
            if ((!token.m164613q() || !StringUtil.m164118d(token.m164604e().m164647N(), Constants.f186710J)) && !token.m164612p()) {
                return m164541m(token, htmlTreeBuilder);
            }
            htmlTreeBuilder.m164453G(this);
            return false;
        }
    },
    AfterHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.6
        /* JADX INFO: renamed from: m */
        private boolean m164542m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.m164722n("body");
            htmlTreeBuilder.m164455H(true);
            return htmlTreeBuilder.mo164506l(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return true;
            }
            if (!token.m164613q()) {
                if (!token.m164612p()) {
                    m164542m(token, htmlTreeBuilder);
                    return true;
                }
                String strM164647N = token.m164603d().m164647N();
                if (StringUtil.m164118d(strM164647N, Constants.f186718d)) {
                    m164542m(token, htmlTreeBuilder);
                    return true;
                }
                if (strM164647N.equals("template")) {
                    htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                    return true;
                }
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            Token.StartTag startTagM164604e = token.m164604e();
            String strM164647N2 = startTagM164604e.m164647N();
            if (strM164647N2.equals("html")) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            }
            if (strM164647N2.equals("body")) {
                htmlTreeBuilder.m164501g0(startTagM164604e);
                htmlTreeBuilder.m164455H(false);
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InBody);
                return true;
            }
            if (strM164647N2.equals("frameset")) {
                htmlTreeBuilder.m164501g0(startTagM164604e);
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InFrameset);
                return true;
            }
            if (!StringUtil.m164118d(strM164647N2, Constants.f186721g)) {
                if (strM164647N2.equals(TtmlNode.TAG_HEAD)) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                m164542m(token, htmlTreeBuilder);
                return true;
            }
            htmlTreeBuilder.m164453G(this);
            Element elementM164475R = htmlTreeBuilder.m164475R();
            htmlTreeBuilder.m164724p(elementM164475R);
            htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
            htmlTreeBuilder.m164470O0(elementM164475R);
            return true;
        }
    },
    InBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.7
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: n */
        private boolean m164543n(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            Token.EndTag endTagM164603d = token.m164603d();
            String strM164647N = endTagM164603d.m164647N();
            strM164647N.hashCode();
            byte b3 = -1;
            switch (strM164647N.hashCode()) {
                case -1321546630:
                    if (strM164647N.equals("template")) {
                        b3 = 0;
                    }
                    break;
                case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                    if (strM164647N.equals(TtmlNode.TAG_P)) {
                        b3 = 1;
                    }
                    break;
                case 3152:
                    if (strM164647N.equals(TtmlNode.TAG_BR)) {
                        b3 = 2;
                    }
                    break;
                case IronSourceConstants.BN_SKIP_RELOAD /* 3200 */:
                    if (strM164647N.equals("dd")) {
                        b3 = 3;
                    }
                    break;
                case 3216:
                    if (strM164647N.equals(C12918ad.f95470l0)) {
                        b3 = 4;
                    }
                    break;
                case 3273:
                    if (strM164647N.equals("h1")) {
                        b3 = 5;
                    }
                    break;
                case 3274:
                    if (strM164647N.equals("h2")) {
                        b3 = 6;
                    }
                    break;
                case 3275:
                    if (strM164647N.equals("h3")) {
                        b3 = 7;
                    }
                    break;
                case 3276:
                    if (strM164647N.equals("h4")) {
                        b3 = 8;
                    }
                    break;
                case 3277:
                    if (strM164647N.equals("h5")) {
                        b3 = 9;
                    }
                    break;
                case 3278:
                    if (strM164647N.equals("h6")) {
                        b3 = 10;
                    }
                    break;
                case 3453:
                    if (strM164647N.equals("li")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 3029410:
                    if (strM164647N.equals("body")) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 3148996:
                    if (strM164647N.equals("form")) {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 3213227:
                    if (strM164647N.equals("html")) {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 3536714:
                    if (strM164647N.equals(TtmlNode.TAG_SPAN)) {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 1869063452:
                    if (strM164647N.equals("sarcasm")) {
                        b3 = Ascii.DLE;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                    return true;
                case 1:
                    if (!htmlTreeBuilder.m164480U(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                        htmlTreeBuilder.m164722n(strM164647N);
                        return htmlTreeBuilder.mo164506l(endTagM164603d);
                    }
                    htmlTreeBuilder.m164461K(strM164647N);
                    if (!htmlTreeBuilder.m164713b(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164449D0(strM164647N);
                    return true;
                case 2:
                    htmlTreeBuilder.m164453G(this);
                    htmlTreeBuilder.m164722n(TtmlNode.TAG_BR);
                    return false;
                case 3:
                case 4:
                    if (!htmlTreeBuilder.m164484W(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164461K(strM164647N);
                    if (!htmlTreeBuilder.m164713b(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164449D0(strM164647N);
                    return true;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    String[] strArr = Constants.f186723i;
                    if (!htmlTreeBuilder.m164488Y(strArr)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164461K(strM164647N);
                    if (!htmlTreeBuilder.m164713b(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164451E0(strArr);
                    return true;
                case 11:
                    if (!htmlTreeBuilder.m164482V(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164461K(strM164647N);
                    if (!htmlTreeBuilder.m164713b(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164449D0(strM164647N);
                    return true;
                case 12:
                    if (!htmlTreeBuilder.m164484W("body")) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    if (htmlTreeBuilder.m164445B0(Constants.f186731q)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164717h(htmlTreeBuilder.m164473Q("body"));
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.AfterBody);
                    return true;
                case 13:
                    if (!htmlTreeBuilder.m164520y0("template")) {
                        FormElement formElementM164471P = htmlTreeBuilder.m164471P();
                        htmlTreeBuilder.m164485W0(null);
                        if (formElementM164471P == null || !htmlTreeBuilder.m164484W(strM164647N)) {
                            htmlTreeBuilder.m164453G(this);
                            return false;
                        }
                        htmlTreeBuilder.m164459J();
                        if (!htmlTreeBuilder.m164713b(strM164647N)) {
                            htmlTreeBuilder.m164453G(this);
                        }
                        htmlTreeBuilder.m164470O0(formElementM164471P);
                    } else {
                        if (!htmlTreeBuilder.m164484W(strM164647N)) {
                            htmlTreeBuilder.m164453G(this);
                            return false;
                        }
                        htmlTreeBuilder.m164459J();
                        if (!htmlTreeBuilder.m164713b(strM164647N)) {
                            htmlTreeBuilder.m164453G(this);
                        }
                        htmlTreeBuilder.m164449D0(strM164647N);
                    }
                    return true;
                case 14:
                    if (!htmlTreeBuilder.m164520y0("body")) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    if (htmlTreeBuilder.m164445B0(Constants.f186731q)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.AfterBody);
                    return htmlTreeBuilder.mo164506l(token);
                case 15:
                case 16:
                    return m164546m(token, htmlTreeBuilder);
                default:
                    if (StringUtil.m164118d(strM164647N, Constants.f186732r)) {
                        return m164544p(token, htmlTreeBuilder);
                    }
                    if (StringUtil.m164118d(strM164647N, Constants.f186730p)) {
                        if (!htmlTreeBuilder.m164484W(strM164647N)) {
                            htmlTreeBuilder.m164453G(this);
                            return false;
                        }
                        htmlTreeBuilder.m164459J();
                        if (!htmlTreeBuilder.m164713b(strM164647N)) {
                            htmlTreeBuilder.m164453G(this);
                        }
                        htmlTreeBuilder.m164449D0(strM164647N);
                    } else {
                        if (!StringUtil.m164118d(strM164647N, Constants.f186726l)) {
                            return m164546m(token, htmlTreeBuilder);
                        }
                        if (!htmlTreeBuilder.m164484W("name")) {
                            if (!htmlTreeBuilder.m164484W(strM164647N)) {
                                htmlTreeBuilder.m164453G(this);
                                return false;
                            }
                            htmlTreeBuilder.m164459J();
                            if (!htmlTreeBuilder.m164713b(strM164647N)) {
                                htmlTreeBuilder.m164453G(this);
                            }
                            htmlTreeBuilder.m164449D0(strM164647N);
                            htmlTreeBuilder.m164518x();
                        }
                    }
                    return true;
            }
        }

        /* JADX INFO: renamed from: p */
        private boolean m164544p(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String strM164647N = token.m164603d().m164647N();
            ArrayList arrayListM164478T = htmlTreeBuilder.m164478T();
            boolean z2 = false;
            int i3 = 0;
            while (i3 < 8) {
                Element elementM164465M = htmlTreeBuilder.m164465M(strM164647N);
                if (elementM164465M == null) {
                    return m164546m(token, htmlTreeBuilder);
                }
                if (!htmlTreeBuilder.m164443A0(elementM164465M)) {
                    htmlTreeBuilder.m164453G(this);
                    htmlTreeBuilder.m164468N0(elementM164465M);
                    return true;
                }
                if (!htmlTreeBuilder.m164484W(elementM164465M.mo164250F())) {
                    htmlTreeBuilder.m164453G(this);
                    return z2;
                }
                if (htmlTreeBuilder.m164712a() != elementM164465M) {
                    htmlTreeBuilder.m164453G(this);
                }
                int size = arrayListM164478T.size();
                Element element = null;
                int iM164456H0 = -1;
                Element element2 = null;
                boolean z3 = false;
                for (int i4 = 1; i4 < size && i4 < 64; i4++) {
                    Element element3 = (Element) arrayListM164478T.get(i4);
                    if (element3 != elementM164465M) {
                        if (z3 && HtmlTreeBuilder.m164439u0(element3)) {
                            element = element3;
                            break;
                        }
                    } else {
                        element2 = (Element) arrayListM164478T.get(i4 - 1);
                        iM164456H0 = htmlTreeBuilder.m164456H0(element3);
                        z3 = true;
                    }
                }
                if (element == null) {
                    htmlTreeBuilder.m164449D0(elementM164465M.mo164250F());
                    htmlTreeBuilder.m164468N0(elementM164465M);
                    return true;
                }
                Element elementM164513u = element;
                Element element4 = elementM164513u;
                for (int i5 = 0; i5 < 3; i5++) {
                    if (htmlTreeBuilder.m164443A0(elementM164513u)) {
                        elementM164513u = htmlTreeBuilder.m164513u(elementM164513u);
                    }
                    if (!htmlTreeBuilder.m164512r0(elementM164513u)) {
                        htmlTreeBuilder.m164470O0(elementM164513u);
                    } else {
                        if (elementM164513u == elementM164465M) {
                            break;
                        }
                        Element element5 = new Element(htmlTreeBuilder.m164727s(elementM164513u.mo164183C(), ParseSettings.f186747d), htmlTreeBuilder.m164467N());
                        htmlTreeBuilder.m164474Q0(elementM164513u, element5);
                        htmlTreeBuilder.m164477S0(elementM164513u, element5);
                        if (element4 == element) {
                            iM164456H0 = htmlTreeBuilder.m164456H0(element5) + 1;
                        }
                        if (element4.mo164256L() != null) {
                            element4.m164342Q();
                        }
                        element5.m164273g0(element4);
                        elementM164513u = element5;
                        element4 = elementM164513u;
                    }
                }
                if (element2 != null) {
                    if (StringUtil.m164118d(element2.mo164250F(), Constants.f186733s)) {
                        if (element4.mo164256L() != null) {
                            element4.m164342Q();
                        }
                        htmlTreeBuilder.m164505k0(element4);
                    } else {
                        if (element4.mo164256L() != null) {
                            element4.m164342Q();
                        }
                        element2.m164273g0(element4);
                    }
                }
                Element element6 = new Element(elementM164465M.m164276h1(), htmlTreeBuilder.m164467N());
                element6.mo164269e().m164168f(elementM164465M.mo164269e());
                element6.m164275h0(element.m164355m());
                element.m164273g0(element6);
                htmlTreeBuilder.m164468N0(elementM164465M);
                htmlTreeBuilder.m164464L0(element6, iM164456H0);
                htmlTreeBuilder.m164470O0(elementM164465M);
                htmlTreeBuilder.m164508m0(element, element6);
                i3++;
                z2 = false;
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:386:0x068e  */
        /* JADX WARN: Code duplicated, block: B:415:0x072e  */
        /* JADX WARN: Code duplicated, block: B:4:0x003e  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: q */
        private boolean m164545q(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            byte b3;
            Element elementM164473Q;
            FormElement formElementM164471P;
            Token.StartTag startTagM164604e = token.m164604e();
            String strM164647N = startTagM164604e.m164647N();
            strM164647N.hashCode();
            switch (strM164647N.hashCode()) {
                case -1644953643:
                    if (strM164647N.equals("frameset")) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1377687758:
                    if (strM164647N.equals("button")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1191214428:
                    if (strM164647N.equals("iframe")) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1134665583:
                    if (strM164647N.equals("keygen")) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1010136971:
                    if (strM164647N.equals("option")) {
                        b3 = 4;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1003243718:
                    if (strM164647N.equals("textarea")) {
                        b3 = 5;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -906021636:
                    if (strM164647N.equals("select")) {
                        b3 = 6;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -891985998:
                    if (strM164647N.equals("strike")) {
                        b3 = 7;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -891980137:
                    if (strM164647N.equals("strong")) {
                        b3 = 8;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -80773204:
                    if (strM164647N.equals("optgroup")) {
                        b3 = 9;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 97:
                    if (strM164647N.equals("a")) {
                        b3 = 10;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 98:
                    if (strM164647N.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                        b3 = Ascii.f52493VT;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 105:
                    if (strM164647N.equals("i")) {
                        b3 = Ascii.f52482FF;
                    } else {
                        b3 = -1;
                    }
                    break;
                case BuildConfig.API_LEVEL /* 115 */:
                    if (strM164647N.equals("s")) {
                        b3 = Ascii.f52480CR;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 117:
                    if (strM164647N.equals("u")) {
                        b3 = Ascii.f52490SO;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3152:
                    if (strM164647N.equals(TtmlNode.TAG_BR)) {
                        b3 = Ascii.f52489SI;
                    } else {
                        b3 = -1;
                    }
                    break;
                case IronSourceConstants.BN_SKIP_RELOAD /* 3200 */:
                    if (strM164647N.equals("dd")) {
                        b3 = Ascii.DLE;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3216:
                    if (strM164647N.equals(C12918ad.f95470l0)) {
                        b3 = 17;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3240:
                    if (strM164647N.equals("em")) {
                        b3 = Ascii.DC2;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3273:
                    if (strM164647N.equals("h1")) {
                        b3 = 19;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3274:
                    if (strM164647N.equals("h2")) {
                        b3 = Ascii.DC4;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3275:
                    if (strM164647N.equals("h3")) {
                        b3 = Ascii.NAK;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3276:
                    if (strM164647N.equals("h4")) {
                        b3 = Ascii.SYN;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3277:
                    if (strM164647N.equals("h5")) {
                        b3 = Ascii.ETB;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3278:
                    if (strM164647N.equals("h6")) {
                        b3 = Ascii.CAN;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3338:
                    if (strM164647N.equals("hr")) {
                        b3 = Ascii.f52481EM;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3453:
                    if (strM164647N.equals("li")) {
                        b3 = Ascii.SUB;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3632:
                    if (strM164647N.equals("rb")) {
                        b3 = Ascii.ESC;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3646:
                    if (strM164647N.equals("rp")) {
                        b3 = Ascii.f52483FS;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3650:
                    if (strM164647N.equals("rt")) {
                        b3 = Ascii.f52484GS;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3712:
                    if (strM164647N.equals(TtmlNode.TAG_TT)) {
                        b3 = Ascii.f52488RS;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 97536:
                    if (strM164647N.equals("big")) {
                        b3 = Ascii.f52492US;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 104387:
                    if (strM164647N.equals("img")) {
                        b3 = 32;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 111267:
                    if (strM164647N.equals("pre")) {
                        b3 = 33;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 113249:
                    if (strM164647N.equals("rtc")) {
                        b3 = 34;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 114276:
                    if (strM164647N.equals("svg")) {
                        b3 = 35;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 117511:
                    if (strM164647N.equals("wbr")) {
                        b3 = 36;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 118811:
                    if (strM164647N.equals("xmp")) {
                        b3 = 37;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3002509:
                    if (strM164647N.equals("area")) {
                        b3 = 38;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3029410:
                    if (strM164647N.equals("body")) {
                        b3 = 39;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3059181:
                    if (strM164647N.equals("code")) {
                        b3 = 40;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3148879:
                    if (strM164647N.equals("font")) {
                        b3 = 41;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3148996:
                    if (strM164647N.equals("form")) {
                        b3 = 42;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3213227:
                    if (strM164647N.equals("html")) {
                        b3 = 43;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3344136:
                    if (strM164647N.equals("math")) {
                        b3 = 44;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3386833:
                    if (strM164647N.equals("nobr")) {
                        b3 = 45;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3536714:
                    if (strM164647N.equals(TtmlNode.TAG_SPAN)) {
                        b3 = 46;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 96620249:
                    if (strM164647N.equals("embed")) {
                        b3 = 47;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 100313435:
                    if (strM164647N.equals("image")) {
                        b3 = 48;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 100358090:
                    if (strM164647N.equals("input")) {
                        b3 = 49;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 109548807:
                    if (strM164647N.equals("small")) {
                        b3 = 50;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 110115790:
                    if (strM164647N.equals(C13832nb.f102275Q)) {
                        b3 = 51;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 181975684:
                    if (strM164647N.equals("listing")) {
                        b3 = 52;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1973234167:
                    if (strM164647N.equals("plaintext")) {
                        b3 = 53;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 2091304424:
                    if (strM164647N.equals("isindex")) {
                        b3 = 54;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 2115613112:
                    if (strM164647N.equals("noembed")) {
                        b3 = 55;
                    } else {
                        b3 = -1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    htmlTreeBuilder.m164453G(this);
                    ArrayList arrayListM164478T = htmlTreeBuilder.m164478T();
                    if (arrayListM164478T.size() == 1) {
                        return false;
                    }
                    if ((arrayListM164478T.size() > 2 && !((Element) arrayListM164478T.get(1)).m164334A("body")) || !htmlTreeBuilder.m164457I()) {
                        return false;
                    }
                    Element element = (Element) arrayListM164478T.get(1);
                    if (element.mo164256L() != null) {
                        element.m164342Q();
                    }
                    while (arrayListM164478T.size() > 1) {
                        arrayListM164478T.remove(arrayListM164478T.size() - 1);
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InFrameset);
                    return true;
                case 1:
                    if (htmlTreeBuilder.m164480U("button")) {
                        htmlTreeBuilder.m164453G(this);
                        htmlTreeBuilder.m164721m("button");
                        htmlTreeBuilder.mo164506l(startTagM164604e);
                    } else {
                        htmlTreeBuilder.m164466M0();
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        htmlTreeBuilder.m164455H(false);
                    }
                    return true;
                case 2:
                    htmlTreeBuilder.m164455H(false);
                    HtmlTreeBuilderState.m164527g(startTagM164604e, htmlTreeBuilder);
                    return true;
                case 3:
                case 15:
                case 32:
                case 36:
                case C24020c9.f164484K /* 38 */:
                case 47:
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164502h0(startTagM164604e);
                    htmlTreeBuilder.m164455H(false);
                    return true;
                case 4:
                case 9:
                    if (htmlTreeBuilder.m164713b("option")) {
                        htmlTreeBuilder.m164721m("option");
                    }
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 5:
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    if (!startTagM164604e.m164643J()) {
                        htmlTreeBuilder.f186909c.m164696x(TokeniserState.Rcdata);
                        htmlTreeBuilder.m164517w0();
                        htmlTreeBuilder.m164455H(false);
                        htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.Text);
                    }
                    return true;
                case 6:
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.m164455H(false);
                    if (!startTagM164604e.f186787h) {
                        HtmlTreeBuilderState htmlTreeBuilderStateM164491Z0 = htmlTreeBuilder.m164491Z0();
                        if (htmlTreeBuilderStateM164491Z0.equals(HtmlTreeBuilderState.InTable) || htmlTreeBuilderStateM164491Z0.equals(HtmlTreeBuilderState.InCaption) || htmlTreeBuilderStateM164491Z0.equals(HtmlTreeBuilderState.InTableBody) || htmlTreeBuilderStateM164491Z0.equals(HtmlTreeBuilderState.InRow) || htmlTreeBuilderStateM164491Z0.equals(HtmlTreeBuilderState.InCell)) {
                            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InSelectInTable);
                        } else {
                            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InSelect);
                        }
                    }
                    return true;
                case 7:
                case 8:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                case 30:
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                case 40:
                case 41:
                case 50:
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164460J0(htmlTreeBuilder.m164501g0(startTagM164604e));
                    return true;
                case 10:
                    if (htmlTreeBuilder.m164465M("a") != null) {
                        htmlTreeBuilder.m164453G(this);
                        htmlTreeBuilder.m164721m("a");
                        Element elementM164473Q2 = htmlTreeBuilder.m164473Q("a");
                        if (elementM164473Q2 != null) {
                            htmlTreeBuilder.m164468N0(elementM164473Q2);
                            htmlTreeBuilder.m164470O0(elementM164473Q2);
                        }
                    }
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164460J0(htmlTreeBuilder.m164501g0(startTagM164604e));
                    return true;
                case 16:
                case 17:
                    htmlTreeBuilder.m164455H(false);
                    ArrayList arrayListM164478T2 = htmlTreeBuilder.m164478T();
                    int size = arrayListM164478T2.size();
                    int i3 = size - 1;
                    int i4 = i3 >= 24 ? size - 25 : 0;
                    while (i3 >= i4) {
                        Element element2 = (Element) arrayListM164478T2.get(i3);
                        if (StringUtil.m164118d(element2.mo164250F(), Constants.f186725k)) {
                            htmlTreeBuilder.m164721m(element2.mo164250F());
                        } else if (!HtmlTreeBuilder.m164439u0(element2) || StringUtil.m164118d(element2.mo164250F(), Constants.f186724j)) {
                            i3--;
                        }
                        if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                            htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        return true;
                    }
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    if (StringUtil.m164118d(htmlTreeBuilder.m164712a().mo164250F(), Constants.f186723i)) {
                        htmlTreeBuilder.m164453G(this);
                        htmlTreeBuilder.m164720k();
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 25:
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164502h0(startTagM164604e);
                    htmlTreeBuilder.m164455H(false);
                    return true;
                case 26:
                    htmlTreeBuilder.m164455H(false);
                    ArrayList arrayListM164478T3 = htmlTreeBuilder.m164478T();
                    for (int size2 = arrayListM164478T3.size() - 1; size2 > 0; size2--) {
                        Element element3 = (Element) arrayListM164478T3.get(size2);
                        if (element3.m164334A("li")) {
                            htmlTreeBuilder.m164721m("li");
                        } else if (!HtmlTreeBuilder.m164439u0(element3) || StringUtil.m164118d(element3.mo164250F(), Constants.f186724j)) {
                        }
                        if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                            htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        return true;
                    }
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 27:
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    if (htmlTreeBuilder.m164484W("ruby")) {
                        htmlTreeBuilder.m164459J();
                        if (!htmlTreeBuilder.m164713b("ruby")) {
                            htmlTreeBuilder.m164453G(this);
                        }
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                    if (htmlTreeBuilder.m164484W("ruby")) {
                        htmlTreeBuilder.m164461K("rtc");
                        if (!htmlTreeBuilder.m164713b("rtc") && !htmlTreeBuilder.m164713b("ruby")) {
                            htmlTreeBuilder.m164453G(this);
                        }
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 33:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.f186908b.m164391D("\n");
                    htmlTreeBuilder.m164455H(false);
                    return true;
                case C24020c9.f164483J /* 35 */:
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164503i0(startTagM164604e, "http://www.w3.org/2000/svg");
                    return true;
                case 37:
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164455H(false);
                    HtmlTreeBuilderState.m164527g(startTagM164604e, htmlTreeBuilder);
                    return true;
                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                    htmlTreeBuilder.m164453G(this);
                    ArrayList arrayListM164478T4 = htmlTreeBuilder.m164478T();
                    if (arrayListM164478T4.size() == 1) {
                        return false;
                    }
                    if ((arrayListM164478T4.size() > 2 && !((Element) arrayListM164478T4.get(1)).m164334A("body")) || htmlTreeBuilder.m164520y0("template")) {
                        return false;
                    }
                    htmlTreeBuilder.m164455H(false);
                    if (startTagM164604e.m164642I() && (elementM164473Q = htmlTreeBuilder.m164473Q("body")) != null) {
                        for (Attribute attribute : startTagM164604e.f186788i) {
                            if (!elementM164473Q.m164358u(attribute.getKey())) {
                                elementM164473Q.mo164269e().m164161G(attribute);
                            }
                        }
                    }
                    return true;
                case 42:
                    if (htmlTreeBuilder.m164471P() != null && !htmlTreeBuilder.m164520y0("template")) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164446C(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164504j0(startTagM164604e, true, true);
                    return true;
                case 43:
                    htmlTreeBuilder.m164453G(this);
                    if (htmlTreeBuilder.m164520y0("template")) {
                        return false;
                    }
                    if (htmlTreeBuilder.m164478T().size() > 0) {
                        Element element4 = (Element) htmlTreeBuilder.m164478T().get(0);
                        if (startTagM164604e.m164642I()) {
                            for (Attribute attribute2 : startTagM164604e.f186788i) {
                                if (!element4.m164358u(attribute2.getKey())) {
                                    element4.mo164269e().m164161G(attribute2);
                                }
                            }
                        }
                    }
                    return true;
                case 44:
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164503i0(startTagM164604e, "http://www.w3.org/1998/Math/MathML");
                    return true;
                case 45:
                    htmlTreeBuilder.m164466M0();
                    if (htmlTreeBuilder.m164484W("nobr")) {
                        htmlTreeBuilder.m164453G(this);
                        htmlTreeBuilder.m164721m("nobr");
                        htmlTreeBuilder.m164466M0();
                    }
                    htmlTreeBuilder.m164460J0(htmlTreeBuilder.m164501g0(startTagM164604e));
                    return true;
                case 46:
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 48:
                    if (htmlTreeBuilder.m164473Q("svg") == null) {
                        return htmlTreeBuilder.mo164506l(startTagM164604e.m164645L("img"));
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    return true;
                case 49:
                    htmlTreeBuilder.m164466M0();
                    if (!htmlTreeBuilder.m164502h0(startTagM164604e).mo164329c("type").equalsIgnoreCase(MRAIDCommunicatorUtil.STATES_HIDDEN)) {
                        htmlTreeBuilder.m164455H(false);
                    }
                    return true;
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    if (htmlTreeBuilder.m164469O().m164206v1() != Document.QuirksMode.quirks && htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.m164455H(false);
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTable);
                    return true;
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                        htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                    }
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.f186909c.m164696x(TokeniserState.PLAINTEXT);
                    return true;
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    htmlTreeBuilder.m164453G(this);
                    if (htmlTreeBuilder.m164471P() != null) {
                        return false;
                    }
                    htmlTreeBuilder.m164722n("form");
                    if (startTagM164604e.m164640G("action") && (formElementM164471P = htmlTreeBuilder.m164471P()) != null && startTagM164604e.m164640G("action")) {
                        formElementM164471P.mo164269e().m164160F("action", startTagM164604e.f186788i.m164172u("action"));
                    }
                    htmlTreeBuilder.m164722n("hr");
                    htmlTreeBuilder.m164722n("label");
                    htmlTreeBuilder.mo164506l(new Token.Character().m164619x(startTagM164604e.m164640G("prompt") ? startTagM164604e.f186788i.m164172u("prompt") : "This is a searchable index. Enter search keywords: "));
                    Attributes attributes = new Attributes();
                    if (startTagM164604e.m164642I()) {
                        for (Attribute attribute3 : startTagM164604e.f186788i) {
                            if (!StringUtil.m164118d(attribute3.getKey(), Constants.f186728n)) {
                                attributes.m164161G(attribute3);
                            }
                        }
                    }
                    attributes.m164160F("name", "isindex");
                    htmlTreeBuilder.m164723o("input", attributes);
                    htmlTreeBuilder.m164721m("label");
                    htmlTreeBuilder.m164722n("hr");
                    htmlTreeBuilder.m164721m("form");
                    return true;
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    HtmlTreeBuilderState.m164527g(startTagM164604e, htmlTreeBuilder);
                    return true;
                default:
                    if (!Tag.m164580t(strM164647N)) {
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                    } else if (StringUtil.m164118d(strM164647N, Constants.f186722h)) {
                        if (htmlTreeBuilder.m164480U(TtmlNode.TAG_P)) {
                            htmlTreeBuilder.m164721m(TtmlNode.TAG_P);
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                    } else {
                        if (StringUtil.m164118d(strM164647N, Constants.f186721g)) {
                            return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                        }
                        if (!StringUtil.m164118d(strM164647N, Constants.f186726l)) {
                            if (StringUtil.m164118d(strM164647N, Constants.f186727m)) {
                                htmlTreeBuilder.m164502h0(startTagM164604e);
                            } else {
                                if (StringUtil.m164118d(strM164647N, Constants.f186729o)) {
                                    htmlTreeBuilder.m164453G(this);
                                    return false;
                                }
                                htmlTreeBuilder.m164466M0();
                                htmlTreeBuilder.m164501g0(startTagM164604e);
                            }
                            return true;
                        }
                        htmlTreeBuilder.m164466M0();
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        htmlTreeBuilder.m164507l0();
                        htmlTreeBuilder.m164455H(false);
                    }
                    return true;
            }
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            switch (C2583025.f186700a[token.f186773b.ordinal()]) {
                case 1:
                    htmlTreeBuilder.m164499f0(token.m164601b());
                    return true;
                case 2:
                    htmlTreeBuilder.m164453G(this);
                    return false;
                case 3:
                    return m164545q(token, htmlTreeBuilder);
                case 4:
                    return m164543n(token, htmlTreeBuilder);
                case 5:
                    Token.Character characterM164600a = token.m164600a();
                    if (characterM164600a.m164620y().equals(HtmlTreeBuilderState.f186674A)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    if (htmlTreeBuilder.m164457I() && HtmlTreeBuilderState.m164529j(characterM164600a)) {
                        htmlTreeBuilder.m164466M0();
                        htmlTreeBuilder.m164496d0(characterM164600a);
                        return true;
                    }
                    htmlTreeBuilder.m164466M0();
                    htmlTreeBuilder.m164496d0(characterM164600a);
                    htmlTreeBuilder.m164455H(false);
                    return true;
                case 6:
                    if (htmlTreeBuilder.m164492a1() > 0) {
                        return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InTemplate);
                    }
                    if (!htmlTreeBuilder.m164445B0(Constants.f186731q)) {
                        return true;
                    }
                    htmlTreeBuilder.m164453G(this);
                    return true;
                default:
                    return true;
            }
        }

        /* JADX INFO: renamed from: m */
        boolean m164546m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String str = token.m164603d().f186786g;
            ArrayList arrayListM164478T = htmlTreeBuilder.m164478T();
            if (htmlTreeBuilder.m164473Q(str) == null) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            for (int size = arrayListM164478T.size() - 1; size >= 0; size--) {
                Element element = (Element) arrayListM164478T.get(size);
                if (element.m164334A(str)) {
                    htmlTreeBuilder.m164461K(str);
                    if (!htmlTreeBuilder.m164713b(str)) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    htmlTreeBuilder.m164449D0(str);
                    break;
                }
                if (HtmlTreeBuilder.m164439u0(element)) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
            }
            return true;
        }
    },
    Text { // from class: org.jsoup.parser.HtmlTreeBuilderState.8
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164608l()) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            if (token.m164611o()) {
                htmlTreeBuilder.m164453G(this);
                htmlTreeBuilder.m164720k();
                htmlTreeBuilder.m164493b1(htmlTreeBuilder.m164447C0());
                return htmlTreeBuilder.mo164506l(token);
            }
            if (!token.m164612p()) {
                return true;
            }
            htmlTreeBuilder.m164720k();
            htmlTreeBuilder.m164493b1(htmlTreeBuilder.m164447C0());
            return true;
        }
    },
    InTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.9
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164608l() && StringUtil.m164118d(htmlTreeBuilder.m164712a().mo164250F(), Constants.f186702B)) {
                htmlTreeBuilder.m164483V0();
                htmlTreeBuilder.m164517w0();
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTableText);
                return htmlTreeBuilder.mo164506l(token);
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (!token.m164613q()) {
                if (!token.m164612p()) {
                    if (!token.m164611o()) {
                        return m164547m(token, htmlTreeBuilder);
                    }
                    if (htmlTreeBuilder.m164713b("html")) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    return true;
                }
                String strM164647N = token.m164603d().m164647N();
                if (strM164647N.equals(C13832nb.f102275Q)) {
                    if (!htmlTreeBuilder.m164494c0(strM164647N)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164449D0(C13832nb.f102275Q);
                    htmlTreeBuilder.m164481U0();
                } else {
                    if (StringUtil.m164118d(strM164647N, Constants.f186701A)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    if (!strM164647N.equals("template")) {
                        return m164547m(token, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                }
                return true;
            }
            Token.StartTag startTagM164604e = token.m164604e();
            String strM164647N2 = startTagM164604e.m164647N();
            if (strM164647N2.equals("caption")) {
                htmlTreeBuilder.m164442A();
                htmlTreeBuilder.m164507l0();
                htmlTreeBuilder.m164501g0(startTagM164604e);
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InCaption);
            } else if (strM164647N2.equals("colgroup")) {
                htmlTreeBuilder.m164442A();
                htmlTreeBuilder.m164501g0(startTagM164604e);
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InColumnGroup);
            } else {
                if (strM164647N2.equals("col")) {
                    htmlTreeBuilder.m164442A();
                    htmlTreeBuilder.m164722n("colgroup");
                    return htmlTreeBuilder.mo164506l(token);
                }
                if (StringUtil.m164118d(strM164647N2, Constants.f186734t)) {
                    htmlTreeBuilder.m164442A();
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTableBody);
                } else {
                    if (StringUtil.m164118d(strM164647N2, Constants.f186735u)) {
                        htmlTreeBuilder.m164442A();
                        htmlTreeBuilder.m164722n("tbody");
                        return htmlTreeBuilder.mo164506l(token);
                    }
                    if (strM164647N2.equals(C13832nb.f102275Q)) {
                        htmlTreeBuilder.m164453G(this);
                        if (!htmlTreeBuilder.m164494c0(strM164647N2)) {
                            return false;
                        }
                        htmlTreeBuilder.m164449D0(strM164647N2);
                        if (htmlTreeBuilder.m164481U0()) {
                            return htmlTreeBuilder.mo164506l(token);
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                        return true;
                    }
                    if (StringUtil.m164118d(strM164647N2, Constants.f186736v)) {
                        return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                    }
                    if (strM164647N2.equals("input")) {
                        if (!startTagM164604e.m164642I() || !startTagM164604e.f186788i.m164172u("type").equalsIgnoreCase(MRAIDCommunicatorUtil.STATES_HIDDEN)) {
                            return m164547m(token, htmlTreeBuilder);
                        }
                        htmlTreeBuilder.m164502h0(startTagM164604e);
                    } else {
                        if (!strM164647N2.equals("form")) {
                            return m164547m(token, htmlTreeBuilder);
                        }
                        htmlTreeBuilder.m164453G(this);
                        if (htmlTreeBuilder.m164471P() != null || htmlTreeBuilder.m164520y0("template")) {
                            return false;
                        }
                        htmlTreeBuilder.m164504j0(startTagM164604e, false, false);
                    }
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: m */
        boolean m164547m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.m164453G(this);
            htmlTreeBuilder.m164487X0(true);
            htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            htmlTreeBuilder.m164487X0(false);
            return true;
        }
    },
    InTableText { // from class: org.jsoup.parser.HtmlTreeBuilderState.10
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.f186773b == Token.TokenType.Character) {
                Token.Character characterM164600a = token.m164600a();
                if (characterM164600a.m164620y().equals(HtmlTreeBuilderState.f186674A)) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                htmlTreeBuilder.m164514v(characterM164600a);
                return true;
            }
            if (htmlTreeBuilder.m164476S().size() > 0) {
                Token token2 = htmlTreeBuilder.f186913g;
                for (Token.Character character : htmlTreeBuilder.m164476S()) {
                    htmlTreeBuilder.f186913g = character;
                    if (HtmlTreeBuilderState.m164529j(character)) {
                        htmlTreeBuilder.m164496d0(character);
                    } else {
                        htmlTreeBuilder.m164453G(this);
                        if (StringUtil.m164118d(htmlTreeBuilder.m164712a().mo164250F(), Constants.f186702B)) {
                            htmlTreeBuilder.m164487X0(true);
                            htmlTreeBuilder.m164458I0(character, HtmlTreeBuilderState.InBody);
                            htmlTreeBuilder.m164487X0(false);
                        } else {
                            htmlTreeBuilder.m164458I0(character, HtmlTreeBuilderState.InBody);
                        }
                    }
                }
                htmlTreeBuilder.f186913g = token2;
                htmlTreeBuilder.m164483V0();
            }
            htmlTreeBuilder.m164493b1(htmlTreeBuilder.m164447C0());
            return htmlTreeBuilder.mo164506l(token);
        }
    },
    InCaption { // from class: org.jsoup.parser.HtmlTreeBuilderState.11
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164612p() && token.m164603d().m164647N().equals("caption")) {
                if (!htmlTreeBuilder.m164494c0("caption")) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                htmlTreeBuilder.m164459J();
                if (!htmlTreeBuilder.m164713b("caption")) {
                    htmlTreeBuilder.m164453G(this);
                }
                htmlTreeBuilder.m164449D0("caption");
                htmlTreeBuilder.m164518x();
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTable);
                return true;
            }
            if ((!token.m164613q() || !StringUtil.m164118d(token.m164604e().m164647N(), Constants.f186740z)) && (!token.m164612p() || !token.m164603d().m164647N().equals(C13832nb.f102275Q))) {
                if (!token.m164612p() || !StringUtil.m164118d(token.m164603d().m164647N(), Constants.f186711K)) {
                    return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
                }
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (!htmlTreeBuilder.m164494c0("caption")) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            htmlTreeBuilder.m164463L(false);
            if (!htmlTreeBuilder.m164713b("caption")) {
                htmlTreeBuilder.m164453G(this);
            }
            htmlTreeBuilder.m164449D0("caption");
            htmlTreeBuilder.m164518x();
            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
            htmlTreeBuilder.m164493b1(htmlTreeBuilderState);
            htmlTreeBuilderState.mo164530k(token, htmlTreeBuilder);
            return true;
        }
    },
    InColumnGroup { // from class: org.jsoup.parser.HtmlTreeBuilderState.12
        /* JADX INFO: renamed from: m */
        private boolean m164531m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (!htmlTreeBuilder.m164713b("colgroup")) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            htmlTreeBuilder.m164720k();
            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTable);
            htmlTreeBuilder.mo164506l(token);
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:36:0x0087  */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            int i3 = C2583025.f186700a[token.f186773b.ordinal()];
            if (i3 == 1) {
                htmlTreeBuilder.m164499f0(token.m164601b());
            } else if (i3 == 2) {
                htmlTreeBuilder.m164453G(this);
            } else if (i3 == 3) {
                Token.StartTag startTagM164604e = token.m164604e();
                String strM164647N = startTagM164604e.m164647N();
                strM164647N.hashCode();
                switch (strM164647N) {
                    case "template":
                        htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                        break;
                    case "col":
                        htmlTreeBuilder.m164502h0(startTagM164604e);
                        break;
                    case "html":
                        return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
                    default:
                        return m164531m(token, htmlTreeBuilder);
                }
            } else {
                if (i3 != 4) {
                    if (i3 == 6 && htmlTreeBuilder.m164713b("html")) {
                        return true;
                    }
                    return m164531m(token, htmlTreeBuilder);
                }
                String strM164647N2 = token.m164603d().m164647N();
                strM164647N2.hashCode();
                if (strM164647N2.equals("template")) {
                    htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                } else {
                    if (!strM164647N2.equals("colgroup")) {
                        return m164531m(token, htmlTreeBuilder);
                    }
                    if (!htmlTreeBuilder.m164713b(strM164647N2)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164720k();
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTable);
                }
            }
            return true;
        }
    },
    InTableBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.13
        /* JADX INFO: renamed from: m */
        private boolean m164532m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InTable);
        }

        /* JADX INFO: renamed from: n */
        private boolean m164533n(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (!htmlTreeBuilder.m164494c0("tbody") && !htmlTreeBuilder.m164494c0("thead") && !htmlTreeBuilder.m164484W("tfoot")) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            htmlTreeBuilder.m164521z();
            htmlTreeBuilder.m164721m(htmlTreeBuilder.m164712a().mo164250F());
            return htmlTreeBuilder.mo164506l(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            int i3 = C2583025.f186700a[token.f186773b.ordinal()];
            if (i3 == 3) {
                Token.StartTag startTagM164604e = token.m164604e();
                String strM164647N = startTagM164604e.m164647N();
                if (strM164647N.equals("tr")) {
                    htmlTreeBuilder.m164521z();
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InRow);
                    return true;
                }
                if (!StringUtil.m164118d(strM164647N, Constants.f186737w)) {
                    return StringUtil.m164118d(strM164647N, Constants.f186703C) ? m164533n(token, htmlTreeBuilder) : m164532m(token, htmlTreeBuilder);
                }
                htmlTreeBuilder.m164453G(this);
                htmlTreeBuilder.m164722n("tr");
                return htmlTreeBuilder.mo164506l(startTagM164604e);
            }
            if (i3 != 4) {
                return m164532m(token, htmlTreeBuilder);
            }
            String strM164647N2 = token.m164603d().m164647N();
            if (!StringUtil.m164118d(strM164647N2, Constants.f186709I)) {
                if (strM164647N2.equals(C13832nb.f102275Q)) {
                    return m164533n(token, htmlTreeBuilder);
                }
                if (!StringUtil.m164118d(strM164647N2, Constants.f186704D)) {
                    return m164532m(token, htmlTreeBuilder);
                }
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (!htmlTreeBuilder.m164494c0(strM164647N2)) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            htmlTreeBuilder.m164521z();
            htmlTreeBuilder.m164720k();
            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTable);
            return true;
        }
    },
    InRow { // from class: org.jsoup.parser.HtmlTreeBuilderState.14
        /* JADX INFO: renamed from: m */
        private boolean m164534m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InTable);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164613q()) {
                Token.StartTag startTagM164604e = token.m164604e();
                String strM164647N = startTagM164604e.m164647N();
                if (StringUtil.m164118d(strM164647N, Constants.f186737w)) {
                    htmlTreeBuilder.m164444B();
                    htmlTreeBuilder.m164501g0(startTagM164604e);
                    htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InCell);
                    htmlTreeBuilder.m164507l0();
                    return true;
                }
                if (!StringUtil.m164118d(strM164647N, Constants.f186705E)) {
                    return m164534m(token, htmlTreeBuilder);
                }
                if (!htmlTreeBuilder.m164494c0("tr")) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                htmlTreeBuilder.m164444B();
                htmlTreeBuilder.m164720k();
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTableBody);
                return htmlTreeBuilder.mo164506l(token);
            }
            if (!token.m164612p()) {
                return m164534m(token, htmlTreeBuilder);
            }
            String strM164647N2 = token.m164603d().m164647N();
            if (strM164647N2.equals("tr")) {
                if (!htmlTreeBuilder.m164494c0(strM164647N2)) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                htmlTreeBuilder.m164444B();
                htmlTreeBuilder.m164720k();
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTableBody);
                return true;
            }
            if (strM164647N2.equals(C13832nb.f102275Q)) {
                if (!htmlTreeBuilder.m164494c0("tr")) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                htmlTreeBuilder.m164444B();
                htmlTreeBuilder.m164720k();
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTableBody);
                return htmlTreeBuilder.mo164506l(token);
            }
            if (!StringUtil.m164118d(strM164647N2, Constants.f186734t)) {
                if (!StringUtil.m164118d(strM164647N2, Constants.f186706F)) {
                    return m164534m(token, htmlTreeBuilder);
                }
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (!htmlTreeBuilder.m164494c0(strM164647N2)) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (!htmlTreeBuilder.m164494c0("tr")) {
                return false;
            }
            htmlTreeBuilder.m164444B();
            htmlTreeBuilder.m164720k();
            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InTableBody);
            return htmlTreeBuilder.mo164506l(token);
        }
    },
    InCell { // from class: org.jsoup.parser.HtmlTreeBuilderState.15
        /* JADX INFO: renamed from: m */
        private boolean m164535m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
        }

        /* JADX INFO: renamed from: n */
        private void m164536n(HtmlTreeBuilder htmlTreeBuilder) {
            if (htmlTreeBuilder.m164494c0("td")) {
                htmlTreeBuilder.m164721m("td");
            } else {
                htmlTreeBuilder.m164721m("th");
            }
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (!token.m164612p()) {
                if (!token.m164613q() || !StringUtil.m164118d(token.m164604e().m164647N(), Constants.f186740z)) {
                    return m164535m(token, htmlTreeBuilder);
                }
                if (htmlTreeBuilder.m164494c0("td") || htmlTreeBuilder.m164494c0("th")) {
                    m164536n(htmlTreeBuilder);
                    return htmlTreeBuilder.mo164506l(token);
                }
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            String strM164647N = token.m164603d().m164647N();
            if (!StringUtil.m164118d(strM164647N, Constants.f186737w)) {
                if (StringUtil.m164118d(strM164647N, Constants.f186738x)) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                if (!StringUtil.m164118d(strM164647N, Constants.f186739y)) {
                    return m164535m(token, htmlTreeBuilder);
                }
                if (htmlTreeBuilder.m164494c0(strM164647N)) {
                    m164536n(htmlTreeBuilder);
                    return htmlTreeBuilder.mo164506l(token);
                }
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (!htmlTreeBuilder.m164494c0(strM164647N)) {
                htmlTreeBuilder.m164453G(this);
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InRow);
                return false;
            }
            htmlTreeBuilder.m164459J();
            if (!htmlTreeBuilder.m164713b(strM164647N)) {
                htmlTreeBuilder.m164453G(this);
            }
            htmlTreeBuilder.m164449D0(strM164647N);
            htmlTreeBuilder.m164518x();
            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.InRow);
            return true;
        }
    },
    InSelect { // from class: org.jsoup.parser.HtmlTreeBuilderState.16
        /* JADX INFO: renamed from: m */
        private boolean m164537m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.m164453G(this);
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            switch (C2583025.f186700a[token.f186773b.ordinal()]) {
                case 1:
                    htmlTreeBuilder.m164499f0(token.m164601b());
                    return true;
                case 2:
                    htmlTreeBuilder.m164453G(this);
                    return false;
                case 3:
                    Token.StartTag startTagM164604e = token.m164604e();
                    String strM164647N = startTagM164604e.m164647N();
                    if (strM164647N.equals("html")) {
                        return htmlTreeBuilder.m164458I0(startTagM164604e, HtmlTreeBuilderState.InBody);
                    }
                    if (strM164647N.equals("option")) {
                        if (htmlTreeBuilder.m164713b("option")) {
                            htmlTreeBuilder.m164721m("option");
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                    } else {
                        if (!strM164647N.equals("optgroup")) {
                            if (strM164647N.equals("select")) {
                                htmlTreeBuilder.m164453G(this);
                                return htmlTreeBuilder.m164721m("select");
                            }
                            if (!StringUtil.m164118d(strM164647N, Constants.f186707G)) {
                                return (strM164647N.equals("script") || strM164647N.equals("template")) ? htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead) : m164537m(token, htmlTreeBuilder);
                            }
                            htmlTreeBuilder.m164453G(this);
                            if (!htmlTreeBuilder.m164490Z("select")) {
                                return false;
                            }
                            htmlTreeBuilder.m164721m("select");
                            return htmlTreeBuilder.mo164506l(startTagM164604e);
                        }
                        if (htmlTreeBuilder.m164713b("option")) {
                            htmlTreeBuilder.m164721m("option");
                        }
                        if (htmlTreeBuilder.m164713b("optgroup")) {
                            htmlTreeBuilder.m164721m("optgroup");
                        }
                        htmlTreeBuilder.m164501g0(startTagM164604e);
                    }
                    return true;
                case 4:
                    String strM164647N2 = token.m164603d().m164647N();
                    strM164647N2.hashCode();
                    switch (strM164647N2) {
                        case "template":
                            return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                        case "option":
                            if (htmlTreeBuilder.m164713b("option")) {
                                htmlTreeBuilder.m164720k();
                            } else {
                                htmlTreeBuilder.m164453G(this);
                            }
                            return true;
                        case "select":
                            if (!htmlTreeBuilder.m164490Z(strM164647N2)) {
                                htmlTreeBuilder.m164453G(this);
                                return false;
                            }
                            htmlTreeBuilder.m164449D0(strM164647N2);
                            htmlTreeBuilder.m164481U0();
                            return true;
                        case "optgroup":
                            if (htmlTreeBuilder.m164713b("option") && htmlTreeBuilder.m164513u(htmlTreeBuilder.m164712a()) != null && htmlTreeBuilder.m164513u(htmlTreeBuilder.m164712a()).m164334A("optgroup")) {
                                htmlTreeBuilder.m164721m("option");
                            }
                            if (htmlTreeBuilder.m164713b("optgroup")) {
                                htmlTreeBuilder.m164720k();
                            } else {
                                htmlTreeBuilder.m164453G(this);
                            }
                            return true;
                        default:
                            return m164537m(token, htmlTreeBuilder);
                    }
                case 5:
                    Token.Character characterM164600a = token.m164600a();
                    if (characterM164600a.m164620y().equals(HtmlTreeBuilderState.f186674A)) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164496d0(characterM164600a);
                    return true;
                case 6:
                    if (!htmlTreeBuilder.m164713b("html")) {
                        htmlTreeBuilder.m164453G(this);
                    }
                    return true;
                default:
                    return m164537m(token, htmlTreeBuilder);
            }
        }
    },
    InSelectInTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.17
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164613q() && StringUtil.m164118d(token.m164604e().m164647N(), Constants.f186708H)) {
                htmlTreeBuilder.m164453G(this);
                htmlTreeBuilder.m164449D0("select");
                htmlTreeBuilder.m164481U0();
                return htmlTreeBuilder.mo164506l(token);
            }
            if (!token.m164612p() || !StringUtil.m164118d(token.m164603d().m164647N(), Constants.f186708H)) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InSelect);
            }
            htmlTreeBuilder.m164453G(this);
            if (!htmlTreeBuilder.m164494c0(token.m164603d().m164647N())) {
                return false;
            }
            htmlTreeBuilder.m164449D0("select");
            htmlTreeBuilder.m164481U0();
            return htmlTreeBuilder.mo164506l(token);
        }
    },
    InTemplate { // from class: org.jsoup.parser.HtmlTreeBuilderState.18
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            switch (C2583025.f186700a[token.f186773b.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
                    return true;
                case 3:
                    String strM164647N = token.m164604e().m164647N();
                    if (StringUtil.m164118d(strM164647N, Constants.f186712L)) {
                        htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                        return true;
                    }
                    if (StringUtil.m164118d(strM164647N, Constants.f186713M)) {
                        htmlTreeBuilder.m164454G0();
                        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
                        htmlTreeBuilder.m164462K0(htmlTreeBuilderState);
                        htmlTreeBuilder.m164493b1(htmlTreeBuilderState);
                        return htmlTreeBuilder.mo164506l(token);
                    }
                    if (strM164647N.equals("col")) {
                        htmlTreeBuilder.m164454G0();
                        HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InColumnGroup;
                        htmlTreeBuilder.m164462K0(htmlTreeBuilderState2);
                        htmlTreeBuilder.m164493b1(htmlTreeBuilderState2);
                        return htmlTreeBuilder.mo164506l(token);
                    }
                    if (strM164647N.equals("tr")) {
                        htmlTreeBuilder.m164454G0();
                        HtmlTreeBuilderState htmlTreeBuilderState3 = HtmlTreeBuilderState.InTableBody;
                        htmlTreeBuilder.m164462K0(htmlTreeBuilderState3);
                        htmlTreeBuilder.m164493b1(htmlTreeBuilderState3);
                        return htmlTreeBuilder.mo164506l(token);
                    }
                    if (strM164647N.equals("td") || strM164647N.equals("th")) {
                        htmlTreeBuilder.m164454G0();
                        HtmlTreeBuilderState htmlTreeBuilderState4 = HtmlTreeBuilderState.InRow;
                        htmlTreeBuilder.m164462K0(htmlTreeBuilderState4);
                        htmlTreeBuilder.m164493b1(htmlTreeBuilderState4);
                        return htmlTreeBuilder.mo164506l(token);
                    }
                    htmlTreeBuilder.m164454G0();
                    HtmlTreeBuilderState htmlTreeBuilderState5 = HtmlTreeBuilderState.InBody;
                    htmlTreeBuilder.m164462K0(htmlTreeBuilderState5);
                    htmlTreeBuilder.m164493b1(htmlTreeBuilderState5);
                    return htmlTreeBuilder.mo164506l(token);
                case 4:
                    if (token.m164603d().m164647N().equals("template")) {
                        htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
                        return true;
                    }
                    htmlTreeBuilder.m164453G(this);
                    return false;
                case 6:
                    if (!htmlTreeBuilder.m164520y0("template")) {
                        return true;
                    }
                    htmlTreeBuilder.m164453G(this);
                    htmlTreeBuilder.m164449D0("template");
                    htmlTreeBuilder.m164518x();
                    htmlTreeBuilder.m164454G0();
                    htmlTreeBuilder.m164481U0();
                    if (htmlTreeBuilder.m164491Z0() == HtmlTreeBuilderState.InTemplate || htmlTreeBuilder.m164492a1() >= 12) {
                        return true;
                    }
                    return htmlTreeBuilder.mo164506l(token);
                default:
                    return true;
            }
        }
    },
    AfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.19
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            Element elementM164473Q = htmlTreeBuilder.m164473Q("html");
            if (HtmlTreeBuilderState.m164529j(token)) {
                if (elementM164473Q != null) {
                    htmlTreeBuilder.m164498e0(token.m164600a(), elementM164473Q);
                    return true;
                }
                htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
                return true;
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("html")) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            }
            if (!token.m164612p() || !token.m164603d().m164647N().equals("html")) {
                if (token.m164611o()) {
                    return true;
                }
                htmlTreeBuilder.m164453G(this);
                htmlTreeBuilder.m164479T0();
                return htmlTreeBuilder.mo164506l(token);
            }
            if (htmlTreeBuilder.m164511p0()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (elementM164473Q != null) {
                htmlTreeBuilder.m164717h(elementM164473Q);
            }
            htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.AfterAfterBody);
            return true;
        }
    },
    InFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.20
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
            } else if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
            } else {
                if (token.m164610n()) {
                    htmlTreeBuilder.m164453G(this);
                    return false;
                }
                if (token.m164613q()) {
                    Token.StartTag startTagM164604e = token.m164604e();
                    String strM164647N = startTagM164604e.m164647N();
                    strM164647N.hashCode();
                    switch (strM164647N) {
                        case "frameset":
                            htmlTreeBuilder.m164501g0(startTagM164604e);
                            break;
                        case "html":
                            return htmlTreeBuilder.m164458I0(startTagM164604e, HtmlTreeBuilderState.InBody);
                        case "frame":
                            htmlTreeBuilder.m164502h0(startTagM164604e);
                            break;
                        case "noframes":
                            return htmlTreeBuilder.m164458I0(startTagM164604e, HtmlTreeBuilderState.InHead);
                        default:
                            htmlTreeBuilder.m164453G(this);
                            return false;
                    }
                } else if (token.m164612p() && token.m164603d().m164647N().equals("frameset")) {
                    if (htmlTreeBuilder.m164713b("html")) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    htmlTreeBuilder.m164720k();
                    if (!htmlTreeBuilder.m164511p0() && !htmlTreeBuilder.m164713b("frameset")) {
                        htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.AfterFrameset);
                    }
                } else {
                    if (!token.m164611o()) {
                        htmlTreeBuilder.m164453G(this);
                        return false;
                    }
                    if (!htmlTreeBuilder.m164713b("html")) {
                        htmlTreeBuilder.m164453G(this);
                    }
                }
            }
            return true;
        }
    },
    AfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.21
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164496d0(token.m164600a());
                return true;
            }
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n()) {
                htmlTreeBuilder.m164453G(this);
                return false;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("html")) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.m164612p() && token.m164603d().m164647N().equals("html")) {
                htmlTreeBuilder.m164493b1(HtmlTreeBuilderState.AfterAfterFrameset);
                return true;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("noframes")) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
            }
            if (token.m164611o()) {
                return true;
            }
            htmlTreeBuilder.m164453G(this);
            return false;
        }
    },
    AfterAfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.22
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n() || (token.m164613q() && token.m164604e().m164647N().equals("html"))) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            }
            if (HtmlTreeBuilderState.m164529j(token)) {
                htmlTreeBuilder.m164498e0(token.m164600a(), htmlTreeBuilder.m164469O());
                return true;
            }
            if (token.m164611o()) {
                return true;
            }
            htmlTreeBuilder.m164453G(this);
            htmlTreeBuilder.m164479T0();
            return htmlTreeBuilder.mo164506l(token);
        }
    },
    AfterAfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.23
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.m164609m()) {
                htmlTreeBuilder.m164499f0(token.m164601b());
                return true;
            }
            if (token.m164610n() || HtmlTreeBuilderState.m164529j(token) || (token.m164613q() && token.m164604e().m164647N().equals("html"))) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.m164611o()) {
                return true;
            }
            if (token.m164613q() && token.m164604e().m164647N().equals("noframes")) {
                return htmlTreeBuilder.m164458I0(token, HtmlTreeBuilderState.InHead);
            }
            htmlTreeBuilder.m164453G(this);
            return false;
        }
    },
    ForeignContent { // from class: org.jsoup.parser.HtmlTreeBuilderState.24
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /* JADX INFO: renamed from: k */
        boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            int i3 = C2583025.f186700a[token.f186773b.ordinal()];
            if (i3 == 1) {
                htmlTreeBuilder.m164499f0(token.m164601b());
            } else if (i3 == 2) {
                htmlTreeBuilder.m164453G(this);
            } else if (i3 == 3) {
                Token.StartTag startTagM164604e = token.m164604e();
                if (StringUtil.m164117c(startTagM164604e.f186786g, Constants.f186714N)) {
                    return m164539m(token, htmlTreeBuilder);
                }
                if (startTagM164604e.f186786g.equals("font") && (startTagM164604e.m164641H("color") || startTagM164604e.m164641H("face") || startTagM164604e.m164641H("size"))) {
                    return m164539m(token, htmlTreeBuilder);
                }
                htmlTreeBuilder.m164503i0(startTagM164604e, htmlTreeBuilder.m164712a().m164276h1().m164586D());
            } else if (i3 == 4) {
                Token.EndTag endTagM164603d = token.m164603d();
                if (endTagM164603d.f186786g.equals(TtmlNode.TAG_BR) || endTagM164603d.f186786g.equals(TtmlNode.TAG_P)) {
                    return m164539m(token, htmlTreeBuilder);
                }
                if (endTagM164603d.f186786g.equals("script") && htmlTreeBuilder.m164714c("script", "http://www.w3.org/2000/svg")) {
                    htmlTreeBuilder.m164720k();
                    return true;
                }
                ArrayList arrayListM164478T = htmlTreeBuilder.m164478T();
                if (arrayListM164478T.isEmpty()) {
                    Validate.m164104l("Stack unexpectedly empty");
                }
                int size = arrayListM164478T.size() - 1;
                Element element = (Element) arrayListM164478T.get(size);
                if (!element.m164334A(endTagM164603d.f186786g)) {
                    htmlTreeBuilder.m164453G(this);
                }
                while (size != 0) {
                    if (element.m164334A(endTagM164603d.f186786g)) {
                        htmlTreeBuilder.m164452F0(element.mo164250F());
                        return true;
                    }
                    size--;
                    element = (Element) arrayListM164478T.get(size);
                    if (element.m164276h1().m164586D().equals("http://www.w3.org/1999/xhtml")) {
                        return m164539m(token, htmlTreeBuilder);
                    }
                }
            } else if (i3 == 5) {
                Token.Character characterM164600a = token.m164600a();
                if (characterM164600a.m164620y().equals(HtmlTreeBuilderState.f186674A)) {
                    htmlTreeBuilder.m164453G(this);
                } else if (HtmlTreeBuilderState.m164529j(characterM164600a)) {
                    htmlTreeBuilder.m164496d0(characterM164600a);
                } else {
                    htmlTreeBuilder.m164496d0(characterM164600a);
                    htmlTreeBuilder.m164455H(false);
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: m */
        boolean m164539m(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.m164491Z0().mo164530k(token, htmlTreeBuilder);
        }
    };


    /* JADX INFO: renamed from: A */
    private static final String f186674A = String.valueOf((char) 0);

    /* JADX INFO: renamed from: org.jsoup.parser.HtmlTreeBuilderState$25 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C2583025 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f186700a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            f186700a = iArr;
            try {
                iArr[Token.TokenType.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f186700a[Token.TokenType.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f186700a[Token.TokenType.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f186700a[Token.TokenType.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f186700a[Token.TokenType.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f186700a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Constants {

        /* JADX INFO: renamed from: a */
        static final String[] f186715a = {"base", "basefont", "bgsound", InterfaceC14040f.b.COMMAND, "link"};

        /* JADX INFO: renamed from: b */
        static final String[] f186716b = {"noframes", TtmlNode.TAG_STYLE};

        /* JADX INFO: renamed from: c */
        static final String[] f186717c = {"body", TtmlNode.TAG_BR, "html"};

        /* JADX INFO: renamed from: d */
        static final String[] f186718d = {"body", TtmlNode.TAG_BR, "html"};

        /* JADX INFO: renamed from: e */
        static final String[] f186719e = {"body", TtmlNode.TAG_BR, TtmlNode.TAG_HEAD, "html"};

        /* JADX INFO: renamed from: f */
        static final String[] f186720f = {"basefont", "bgsound", "link", "meta", "noframes", TtmlNode.TAG_STYLE};

        /* JADX INFO: renamed from: g */
        static final String[] f186721g = {"base", "basefont", "bgsound", InterfaceC14040f.b.COMMAND, "link", "meta", "noframes", "script", TtmlNode.TAG_STYLE, "template", "title"};

        /* JADX INFO: renamed from: h */
        static final String[] f186722h = {"address", "article", "aside", "blockquote", TtmlNode.CENTER, "details", "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", TtmlNode.TAG_P, "section", "summary", "ul"};

        /* JADX INFO: renamed from: i */
        static final String[] f186723i = {"h1", "h2", "h3", "h4", "h5", "h6"};

        /* JADX INFO: renamed from: j */
        static final String[] f186724j = {"address", TtmlNode.TAG_DIV, TtmlNode.TAG_P};

        /* JADX INFO: renamed from: k */
        static final String[] f186725k = {"dd", C12918ad.f95470l0};

        /* JADX INFO: renamed from: l */
        static final String[] f186726l = {"applet", "marquee", "object"};

        /* JADX INFO: renamed from: m */
        static final String[] f186727m = {"param", "source", "track"};

        /* JADX INFO: renamed from: n */
        static final String[] f186728n = {"action", "name", "prompt"};

        /* JADX INFO: renamed from: o */
        static final String[] f186729o = {"caption", "col", "colgroup", "frame", TtmlNode.TAG_HEAD, "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: p */
        static final String[] f186730p = {"address", "article", "aside", "blockquote", "button", TtmlNode.CENTER, "details", "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};

        /* JADX INFO: renamed from: q */
        static final String[] f186731q = {"body", "dd", C12918ad.f95470l0, "html", "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: r */
        static final String[] f186732r = {"a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", TtmlNode.TAG_TT, "u"};

        /* JADX INFO: renamed from: s */
        static final String[] f186733s = {C13832nb.f102275Q, "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: t */
        static final String[] f186734t = {"tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: u */
        static final String[] f186735u = {"td", "th", "tr"};

        /* JADX INFO: renamed from: v */
        static final String[] f186736v = {"script", TtmlNode.TAG_STYLE, "template"};

        /* JADX INFO: renamed from: w */
        static final String[] f186737w = {"td", "th"};

        /* JADX INFO: renamed from: x */
        static final String[] f186738x = {"body", "caption", "col", "colgroup", "html"};

        /* JADX INFO: renamed from: y */
        static final String[] f186739y = {C13832nb.f102275Q, "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: z */
        static final String[] f186740z = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: A */
        static final String[] f186701A = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: B */
        static final String[] f186702B = {C13832nb.f102275Q, "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: C */
        static final String[] f186703C = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: D */
        static final String[] f186704D = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};

        /* JADX INFO: renamed from: E */
        static final String[] f186705E = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: F */
        static final String[] f186706F = {"body", "caption", "col", "colgroup", "html", "td", "th"};

        /* JADX INFO: renamed from: G */
        static final String[] f186707G = {"input", "keygen", "textarea"};

        /* JADX INFO: renamed from: H */
        static final String[] f186708H = {"caption", C13832nb.f102275Q, "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: I */
        static final String[] f186709I = {"tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: J */
        static final String[] f186710J = {TtmlNode.TAG_HEAD, "noscript"};

        /* JADX INFO: renamed from: K */
        static final String[] f186711K = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: L */
        static final String[] f186712L = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", TtmlNode.TAG_STYLE, "template", "title"};

        /* JADX INFO: renamed from: M */
        static final String[] f186713M = {"caption", "colgroup", "tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: N */
        static final String[] f186714N = {DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "big", "blockquote", "body", TtmlNode.TAG_BR, TtmlNode.CENTER, "code", "dd", TtmlNode.TAG_DIV, "dl", C12918ad.f95470l0, "em", "embed", "h1", "h2", "h3", "h4", "h5", "h6", TtmlNode.TAG_HEAD, "hr", "i", "img", "li", "listing", "menu", "meta", "nobr", "ol", TtmlNode.TAG_P, "pre", "ruby", "s", "small", TtmlNode.TAG_SPAN, "strike", "strong", "sub", "sup", C13832nb.f102275Q, TtmlNode.TAG_TT, "u", "ul", "var"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m164527g(Token.StartTag startTag, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.f186909c.m164696x(TokeniserState.Rawtext);
        htmlTreeBuilder.m164517w0();
        htmlTreeBuilder.m164493b1(Text);
        htmlTreeBuilder.m164501g0(startTag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static void m164528i(Token.StartTag startTag, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.f186909c.m164696x(TokeniserState.Rcdata);
        htmlTreeBuilder.m164517w0();
        htmlTreeBuilder.m164493b1(Text);
        htmlTreeBuilder.m164501g0(startTag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static boolean m164529j(Token token) {
        if (token.m164608l()) {
            return StringUtil.m164120f(token.m164600a().m164620y());
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    abstract boolean mo164530k(Token token, HtmlTreeBuilder htmlTreeBuilder);
}
