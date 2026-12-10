package org.jsoup.nodes;

import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;

/* JADX INFO: loaded from: classes4.dex */
final class NodeUtils {
    /* JADX INFO: renamed from: a */
    static Document.OutputSettings m164367a(Node node) {
        Document documentM164338K = node.m164338K();
        if (documentM164338K == null) {
            documentM164338K = new Document("");
        }
        return documentM164338K.m164203s1();
    }

    /* JADX INFO: renamed from: b */
    static Parser m164368b(Node node) {
        Document documentM164338K = node.m164338K();
        return (documentM164338K == null || documentM164338K.m164205u1() == null) ? new Parser(new HtmlTreeBuilder()) : documentM164338K.m164205u1();
    }

    /* JADX INFO: renamed from: c */
    static Spliterator m164369c(Iterator it) {
        return Spliterators.spliteratorUnknownSize(it, FloatWebTemplateView.FLOAT_MINI_CARD);
    }

    /* JADX INFO: renamed from: d */
    static Stream m164370d(Node node, Class cls) {
        return StreamSupport.stream(m164369c(new NodeIterator(node, cls)), false);
    }
}
