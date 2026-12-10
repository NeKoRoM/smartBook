package okio.internal;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.Okio;
import okio.Path;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aF\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0002\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\u001c\u0010\u0013\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\nH\u0000\u001a\u0014\u0010\u0016\u001a\u00020\n*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000¨\u0006\u001c"}, m150671d2 = {"collectRecursively", "", "Lkotlin/sequences/SequenceScope;", "Lokio/Path;", "fileSystem", "Lokio/FileSystem;", "stack", "Lkotlin/collections/ArrayDeque;", "path", "followSymlinks", "", "postorder", "(Lkotlin/sequences/SequenceScope;Lokio/FileSystem;Lkotlin/collections/ArrayDeque;Lokio/Path;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commonCopy", "source", "target", "commonCreateDirectories", "dir", "mustCreate", "commonDeleteRecursively", "fileOrDirectory", "mustExist", "commonExists", "commonListRecursively", "Lkotlin/sequences/Sequence;", "commonMetadata", "Lokio/FileMetadata;", "symlinkTarget", "okio"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class FileSystem {

    /* JADX INFO: renamed from: okio.internal.-FileSystem$collectRecursively$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "okio.internal.-FileSystem", m151441f = "FileSystem.kt", m151442l = {116, TsExtractor.TS_STREAM_TYPE_E_AC3, 145}, m151443m = "collectRecursively")
    static final class C254111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C254111(Continuation<? super C254111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lokio/Path;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "okio.internal.-FileSystem$commonListRecursively$1", m151441f = "FileSystem.kt", m151442l = {96}, m151443m = "invokeSuspend")
    static final class C254121 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C254121(Path path, okio.FileSystem fileSystem, boolean z2, Continuation<? super C254121> continuation) {
            super(2, continuation);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C254121 c254121 = new C254121(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, continuation);
            c254121.L$0 = obj;
            return c254121;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull SequenceScope<? super Path> sequenceScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C254121) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            SequenceScope sequenceScope;
            ArrayDeque arrayDeque;
            Iterator<Path> it;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SequenceScope sequenceScope2 = (SequenceScope) this.L$0;
                ArrayDeque arrayDeque2 = new ArrayDeque();
                arrayDeque2.addLast(this.$dir);
                sequenceScope = sequenceScope2;
                arrayDeque = arrayDeque2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                ArrayDeque arrayDeque3 = (ArrayDeque) this.L$1;
                SequenceScope sequenceScope3 = (SequenceScope) this.L$0;
                ResultKt.m150695b(obj);
                arrayDeque = arrayDeque3;
                sequenceScope = sequenceScope3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                okio.FileSystem fileSystem = this.$this_commonListRecursively;
                boolean z2 = this.$followSymlinks;
                this.L$0 = sequenceScope;
                this.L$1 = arrayDeque;
                this.L$2 = it;
                this.label = 1;
                if (FileSystem.collectRecursively(sequenceScope, fileSystem, arrayDeque, next, z2, false, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #1 {all -> 0x005d, blocks: (B:17:0x0058, B:48:0x00f0, B:50:0x00f6), top: B:69:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:0: B:48:0x00f0->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Nullable
    public static final Object collectRecursively(@NotNull SequenceScope<? super Path> sequenceScope, @NotNull okio.FileSystem fileSystem, @NotNull ArrayDeque<Path> arrayDeque, @NotNull Path path, boolean z2, boolean z3, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C254111 c254111;
        okio.FileSystem fileSystem2;
        ArrayDeque<Path> arrayDeque2;
        boolean z4;
        okio.FileSystem fileSystem3;
        SequenceScope<? super Path> sequenceScope2;
        boolean z5;
        ArrayDeque<Path> arrayDeque3;
        Path path2;
        boolean z6;
        boolean z7;
        Iterator<Path> it;
        Path next;
        Path path3 = path;
        boolean z8 = z3;
        if (continuation instanceof C254111) {
            c254111 = (C254111) continuation;
            int i3 = c254111.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c254111.label = i3 - Integer.MIN_VALUE;
            } else {
                c254111 = new C254111(continuation);
            }
        } else {
            c254111 = new C254111(continuation);
        }
        Object obj = c254111.result;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c254111.label;
        int i5 = 0;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (z8) {
                fileSystem2 = fileSystem;
                arrayDeque2 = arrayDeque;
                z4 = z2;
            } else {
                c254111.L$0 = sequenceScope;
                fileSystem2 = fileSystem;
                c254111.L$1 = fileSystem2;
                arrayDeque2 = arrayDeque;
                c254111.L$2 = arrayDeque2;
                c254111.L$3 = path3;
                z4 = z2;
                c254111.Z$0 = z4;
                c254111.Z$1 = z8;
                c254111.label = 1;
                if (sequenceScope.mo157773a(path3, c254111) == objF) {
                    return objF;
                }
            }
            fileSystem3 = fileSystem2;
            boolean z9 = z4;
            sequenceScope2 = sequenceScope;
            z5 = z9;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    z7 = c254111.Z$1;
                    z6 = c254111.Z$0;
                    it = (Iterator) c254111.L$4;
                    path2 = (Path) c254111.L$3;
                    arrayDeque3 = (ArrayDeque) c254111.L$2;
                    fileSystem3 = (okio.FileSystem) c254111.L$1;
                    sequenceScope2 = (SequenceScope) c254111.L$0;
                    try {
                        ResultKt.m150695b(obj);
                        while (it.hasNext()) {
                            next = it.next();
                            c254111.L$0 = sequenceScope2;
                            c254111.L$1 = fileSystem3;
                            c254111.L$2 = arrayDeque3;
                            c254111.L$3 = path2;
                            c254111.L$4 = it;
                            c254111.Z$0 = z6;
                            c254111.Z$1 = z7;
                            c254111.label = 2;
                            if (collectRecursively(sequenceScope2, fileSystem3, arrayDeque3, next, z6, z7, c254111) == objF) {
                                return objF;
                            }
                        }
                        arrayDeque3.removeLast();
                        z8 = z7;
                        path3 = path2;
                        if (z8) {
                            return Unit.f175455a;
                        }
                        c254111.L$0 = null;
                        c254111.L$1 = null;
                        c254111.L$2 = null;
                        c254111.L$3 = null;
                        c254111.L$4 = null;
                        c254111.label = 3;
                        if (sequenceScope2.mo157773a(path3, c254111) == objF) {
                            return objF;
                        }
                    } catch (Throwable th) {
                        th = th;
                        arrayDeque3.removeLast();
                        throw th;
                    }
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            boolean z10 = c254111.Z$1;
            boolean z11 = c254111.Z$0;
            Path path4 = (Path) c254111.L$3;
            arrayDeque2 = (ArrayDeque) c254111.L$2;
            fileSystem3 = (okio.FileSystem) c254111.L$1;
            sequenceScope2 = (SequenceScope) c254111.L$0;
            ResultKt.m150695b(obj);
            z8 = z10;
            z5 = z11;
            path3 = path4;
        }
        List<Path> listListOrNull = fileSystem3.listOrNull(path3);
        if (listListOrNull == null) {
            listListOrNull = CollectionsKt.m151042n();
        }
        if (!listListOrNull.isEmpty()) {
            Path path5 = path3;
            while (true) {
                if (z5 && arrayDeque2.contains(path5)) {
                    throw new IOException("symlink cycle at " + path3);
                }
                Path pathSymlinkTarget = symlinkTarget(fileSystem3, path5);
                if (pathSymlinkTarget != null) {
                    i5++;
                    path5 = pathSymlinkTarget;
                } else if (z5 || i5 == 0) {
                    arrayDeque2.addLast(path5);
                    try {
                        arrayDeque3 = arrayDeque2;
                        path2 = path3;
                        z6 = z5;
                        z7 = z8;
                        it = listListOrNull.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            c254111.L$0 = sequenceScope2;
                            c254111.L$1 = fileSystem3;
                            c254111.L$2 = arrayDeque3;
                            c254111.L$3 = path2;
                            c254111.L$4 = it;
                            c254111.Z$0 = z6;
                            c254111.Z$1 = z7;
                            c254111.label = 2;
                            if (collectRecursively(sequenceScope2, fileSystem3, arrayDeque3, next, z6, z7, c254111) == objF) {
                                return objF;
                            }
                        }
                        arrayDeque3.removeLast();
                        z8 = z7;
                        path3 = path2;
                    } catch (Throwable th2) {
                        th = th2;
                        arrayDeque3 = arrayDeque2;
                        arrayDeque3.removeLast();
                        throw th;
                    }
                }
            }
        }
        if (z8) {
            return Unit.f175455a;
        }
        c254111.L$0 = null;
        c254111.L$1 = null;
        c254111.L$2 = null;
        c254111.L$3 = null;
        c254111.L$4 = null;
        c254111.label = 3;
        if (sequenceScope2.mo157773a(path3, c254111) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    public static final void commonCopy(@NotNull okio.FileSystem fileSystem, @NotNull Path source, @NotNull Path target) throws IOException {
        Long lValueOf;
        Throwable th;
        Long lValueOf2;
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(target, "target");
        Source source2 = fileSystem.source(source);
        Throwable th2 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(target));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source2));
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = null;
            } catch (Throwable th4) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.m150662a(th4, th5);
                    }
                }
                th = th4;
                lValueOf2 = null;
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.m151741g(lValueOf2);
            lValueOf = Long.valueOf(lValueOf2.longValue());
            if (source2 != null) {
                try {
                    source2.close();
                } catch (Throwable th6) {
                    th2 = th6;
                }
            }
            if (th2 != null) {
                throw th2;
            }
            Intrinsics.m151741g(lValueOf);
        } catch (Throwable th7) {
            if (source2 != null) {
                try {
                    source2.close();
                } catch (Throwable th8) {
                    ExceptionsKt.m150662a(th7, th8);
                }
            }
            th2 = th7;
            lValueOf = null;
        }
    }

    public static final void commonCreateDirectories(@NotNull okio.FileSystem fileSystem, @NotNull Path dir, boolean z2) throws IOException {
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(dir, "dir");
        ArrayDeque arrayDeque = new ArrayDeque();
        for (Path pathParent = dir; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            arrayDeque.addFirst(pathParent);
        }
        if (z2 && arrayDeque.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(@NotNull okio.FileSystem fileSystem, @NotNull Path fileOrDirectory, boolean z2) throws IOException {
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(fileOrDirectory, "fileOrDirectory");
        Iterator f180295a = SequencesKt.m157778b(new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, fileOrDirectory, null)).getF180295a();
        while (f180295a.hasNext()) {
            fileSystem.delete((Path) f180295a.next(), z2 && !f180295a.hasNext());
        }
    }

    public static final boolean commonExists(@NotNull okio.FileSystem fileSystem, @NotNull Path path) throws IOException {
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    @NotNull
    public static final Sequence<Path> commonListRecursively(@NotNull okio.FileSystem fileSystem, @NotNull Path dir, boolean z2) throws IOException {
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(dir, "dir");
        return SequencesKt.m157778b(new C254121(dir, fileSystem, z2, null));
    }

    @NotNull
    public static final FileMetadata commonMetadata(@NotNull okio.FileSystem fileSystem, @NotNull Path path) throws IOException {
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    @Nullable
    public static final Path symlinkTarget(@NotNull okio.FileSystem fileSystem, @NotNull Path path) throws IOException {
        Intrinsics.m151744j(fileSystem, "<this>");
        Intrinsics.m151744j(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        Intrinsics.m151741g(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
