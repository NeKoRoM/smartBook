package timber.log;

import android.os.Build;
import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, m150671d2 = {"Ltimber/log/Timber;", "", "a", "DebugTree", "Forest", "Tree", "timber_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class Timber {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final ArrayList f195264b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private static volatile Tree[] f195265c = new Tree[0];

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00060\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m150671d2 = {"Ltimber/log/Timber$DebugTree;", "Ltimber/log/Timber$Tree;", "<init>", "()V", "Ljava/lang/StackTraceElement;", "element", "", "l", "(Ljava/lang/StackTraceElement;)Ljava/lang/String;", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "tag", PglCryptUtils.KEY_MESSAGE, "", "t", "", "j", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "fqcnIgnore", "f", "()Ljava/lang/String;", "c", "Companion", "timber_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class DebugTree extends Tree {

        /* JADX INFO: renamed from: d */
        private static final Pattern f195267d = Pattern.compile("(\\$\\d+)+$");

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List fqcnIgnore = CollectionsKt.m151045q(Timber.class.getName(), Companion.class.getName(), Tree.class.getName(), DebugTree.class.getName());

        @Override // timber.log.Timber.Tree
        /* JADX INFO: renamed from: f */
        public String mo168036f() {
            String strMo168036f = super.mo168036f();
            if (strMo168036f != null) {
                return strMo168036f;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Intrinsics.m151743i(stackTrace, "Throwable().stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (!this.fqcnIgnore.contains(stackTraceElement.getClassName())) {
                    return m168037l(stackTraceElement);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        @Override // timber.log.Timber.Tree
        /* JADX INFO: renamed from: j */
        protected void mo150j(int priority, String tag, String message, Throwable t2) {
            int iMin;
            Intrinsics.m151744j(message, "message");
            if (message.length() < 4000) {
                if (priority == 7) {
                    Log.wtf(tag, message);
                    return;
                } else {
                    Log.println(priority, tag, message);
                    return;
                }
            }
            int length = message.length();
            int i3 = 0;
            while (i3 < length) {
                int iJ0 = StringsKt.m158033j0(message, '\n', i3, false, 4, null);
                if (iJ0 == -1) {
                    iJ0 = length;
                }
                while (true) {
                    iMin = Math.min(iJ0, i3 + 4000);
                    String strSubstring = message.substring(i3, iMin);
                    Intrinsics.m151743i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (priority == 7) {
                        Log.wtf(tag, strSubstring);
                    } else {
                        Log.println(priority, tag, strSubstring);
                    }
                    if (iMin >= iJ0) {
                        break;
                    } else {
                        i3 = iMin;
                    }
                }
                i3 = iMin + 1;
            }
        }

        /* JADX INFO: renamed from: l */
        protected String m168037l(StackTraceElement element) {
            Intrinsics.m151744j(element, "element");
            String className = element.getClassName();
            Intrinsics.m151743i(className, "element.className");
            String strD1 = StringsKt.m158022d1(className, '.', null, 2, null);
            Matcher matcher = f195267d.matcher(strD1);
            if (matcher.find()) {
                strD1 = matcher.replaceAll("");
                Intrinsics.m151743i(strD1, "m.replaceAll(\"\")");
            }
            if (strD1.length() <= 23 || Build.VERSION.SDK_INT >= 26) {
                return strD1;
            }
            String strSubstring = strD1.substring(0, 23);
            Intrinsics.m151743i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
    }

    /* JADX INFO: renamed from: timber.log.Timber$Forest, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\f\u001a\u00020\t2\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Ltimber/log/Timber$Forest;", "Ltimber/log/Timber$Tree;", "<init>", "()V", "", PglCryptUtils.KEY_MESSAGE, "", "", "args", "", "g", "(Ljava/lang/String;[Ljava/lang/Object;)V", "a", "", "t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)V", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "tag", "j", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "m", "(Ljava/lang/String;)Ltimber/log/Timber$Tree;", "tree", "l", "(Ltimber/log/Timber$Tree;)V", "treeArray", "[Ltimber/log/Timber$Tree;", "Ljava/util/ArrayList;", "trees", "Ljava/util/ArrayList;", "timber_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion extends Tree {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // timber.log.Timber.Tree
        /* JADX INFO: renamed from: a */
        public void mo168038a(String message, Object... args) {
            Intrinsics.m151744j(args, "args");
            for (Tree tree : Timber.f195265c) {
                tree.mo168038a(message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // timber.log.Timber.Tree
        /* JADX INFO: renamed from: b */
        public void mo168039b(Throwable t2) {
            for (Tree tree : Timber.f195265c) {
                tree.mo168039b(t2);
            }
        }

        @Override // timber.log.Timber.Tree
        /* JADX INFO: renamed from: g */
        public void mo168040g(String message, Object... args) {
            Intrinsics.m151744j(args, "args");
            for (Tree tree : Timber.f195265c) {
                tree.mo168040g(message, Arrays.copyOf(args, args.length));
            }
        }

        @Override // timber.log.Timber.Tree
        /* JADX INFO: renamed from: j */
        protected void mo150j(int priority, String tag, String message, Throwable t2) {
            Intrinsics.m151744j(message, "message");
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: l */
        public final void m168041l(Tree tree) {
            Intrinsics.m151744j(tree, "tree");
            if (!(tree != this)) {
                throw new IllegalArgumentException("Cannot plant Timber into itself.");
            }
            synchronized (Timber.f195264b) {
                Timber.f195264b.add(tree);
                Object[] array = Timber.f195264b.toArray(new Tree[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                Timber.f195265c = (Tree[]) array;
                Unit unit = Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: m */
        public final Tree m168042m(String tag) {
            Intrinsics.m151744j(tag, "tag");
            Tree[] treeArr = Timber.f195265c;
            int length = treeArr.length;
            int i3 = 0;
            while (i3 < length) {
                Tree tree = treeArr[i3];
                i3++;
                tree.getExplicitTag().set(tag);
            }
            return this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0011\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\nH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H$¢\u0006\u0004\b\u001e\u0010\u001fR \u0010$\u001a\b\u0012\u0004\u0012\u00020\b0 8@X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\b8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Ltimber/log/Timber$Tree;", "", "<init>", "()V", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "t", "", PglCryptUtils.KEY_MESSAGE, "", "args", "", CampaignEx.JSON_KEY_AD_K, "(ILjava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "e", "(Ljava/lang/Throwable;)Ljava/lang/String;", "g", "(Ljava/lang/String;[Ljava/lang/Object;)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)V", "", "h", "(I)Z", "tag", "i", "(Ljava/lang/String;I)Z", "c", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "j", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Ljava/lang/ThreadLocal;", "Ljava/lang/ThreadLocal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/ThreadLocal;", "explicitTag", "f", "()Ljava/lang/String;", "timber_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class Tree {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ThreadLocal explicitTag = new ThreadLocal();

        /* JADX WARN: Failed to analyze thrown exceptions
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
         */
        /* JADX INFO: renamed from: e */
        private final String m168043e(Throwable t2) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            t2.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            Intrinsics.m151743i(string, "sw.toString()");
            return string;
        }

        /* JADX INFO: renamed from: k */
        private final void m168044k(int priority, Throwable t2, String message, Object... args) {
            String strMo168036f = mo168036f();
            if (m168048i(strMo168036f, priority)) {
                if (message != null && message.length() != 0) {
                    if (!(args.length == 0)) {
                        message = m168045c(message, args);
                    }
                    if (t2 != null) {
                        message = ((Object) message) + '\n' + m168043e(t2);
                    }
                } else if (t2 == null) {
                    return;
                } else {
                    message = m168043e(t2);
                }
                mo150j(priority, strMo168036f, message, t2);
            }
        }

        /* JADX WARN: Failed to analyze thrown exceptions
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
        	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
         */
        /* JADX INFO: renamed from: a */
        public void mo168038a(String message, Object... args) {
            Intrinsics.m151744j(args, "args");
            m168044k(6, null, message, Arrays.copyOf(args, args.length));
        }

        /* JADX INFO: renamed from: b */
        public void mo168039b(Throwable t2) {
            m168044k(6, t2, null, new Object[0]);
        }

        /* JADX INFO: renamed from: c */
        protected String m168045c(String message, Object[] args) {
            Intrinsics.m151744j(message, "message");
            Intrinsics.m151744j(args, "args");
            Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
            String str = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.m151743i(str, "java.lang.String.format(this, *args)");
            return str;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final /* synthetic */ ThreadLocal getExplicitTag() {
            return this.explicitTag;
        }

        /* JADX INFO: renamed from: f */
        public /* synthetic */ String mo168036f() {
            String str = (String) this.explicitTag.get();
            if (str != null) {
                this.explicitTag.remove();
            }
            return str;
        }

        /* JADX INFO: renamed from: g */
        public void mo168040g(String message, Object... args) {
            Intrinsics.m151744j(args, "args");
            m168044k(4, null, message, Arrays.copyOf(args, args.length));
        }

        /* JADX INFO: renamed from: h */
        protected boolean m168047h(int priority) {
            return true;
        }

        /* JADX INFO: renamed from: i */
        protected boolean m168048i(String tag, int priority) {
            return m168047h(priority);
        }

        /* JADX INFO: renamed from: j */
        protected abstract void mo150j(int priority, String tag, String message, Throwable t2);
    }
}
