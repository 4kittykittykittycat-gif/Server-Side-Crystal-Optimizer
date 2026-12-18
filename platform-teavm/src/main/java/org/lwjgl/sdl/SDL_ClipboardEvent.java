package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_ClipboardEvent {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public int type() { Object v = this.__f.get("type"); return v == null ? 0 : (Integer) v; }
	public boolean owner() { Object v = this.__f.get("owner"); return v == null ? false : (Boolean) v; }
	public SDL_ClipboardEvent type(int p0) { this.__f.put("type", p0); return this; }
	public SDL_ClipboardEvent owner(boolean p0) { this.__f.put("owner", p0); return this; }
	public SDL_ClipboardEvent set(int p0, long p1, boolean p2, int p3, org.lwjgl.PointerBuffer p4) { return this; }
	public SDL_ClipboardEvent set(SDL_ClipboardEvent p0) { this.__f.put("set", p0); return this; }
	public static SDL_ClipboardEvent malloc() { return new SDL_ClipboardEvent(); }
	public static SDL_ClipboardEvent calloc() { return new SDL_ClipboardEvent(); }
	public static SDL_ClipboardEvent create() { return new SDL_ClipboardEvent(); }
	public static SDL_ClipboardEvent create(long p0) { return new SDL_ClipboardEvent(); }
	public static SDL_ClipboardEvent.Buffer malloc(int p0) { return new SDL_ClipboardEvent.Buffer(); }
	public static SDL_ClipboardEvent.Buffer calloc(int p0) { return new SDL_ClipboardEvent.Buffer(); }
	public static SDL_ClipboardEvent.Buffer create(int p0) { return new SDL_ClipboardEvent.Buffer(); }
	public static SDL_ClipboardEvent.Buffer create(long p0, int p1) { return new SDL_ClipboardEvent.Buffer(); }
	public static SDL_ClipboardEvent malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_ClipboardEvent(); }
	public static SDL_ClipboardEvent calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_ClipboardEvent(); }
	public static SDL_ClipboardEvent.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_ClipboardEvent.Buffer(); }
	public static SDL_ClipboardEvent.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_ClipboardEvent.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_ClipboardEvent> {
		private final java.util.ArrayList<SDL_ClipboardEvent> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_ClipboardEvent get(int i) { while (items.size() <= i) items.add(new SDL_ClipboardEvent()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_ClipboardEvent> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}
		public int type() { return 0; }
		public boolean owner() { return false; }
		public SDL_ClipboardEvent.Buffer type(int p0) { return this; }
		public SDL_ClipboardEvent.Buffer owner(boolean p0) { return this; }
	}
}
