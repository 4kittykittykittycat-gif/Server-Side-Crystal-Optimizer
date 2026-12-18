package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_TextEditingEvent {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public int type() { Object v = this.__f.get("type"); return v == null ? 0 : (Integer) v; }
	public java.nio.ByteBuffer text() { return (java.nio.ByteBuffer) this.__f.get("text"); }
	public java.lang.String textString() { return (java.lang.String) this.__f.get("textString"); }
	public int start() { Object v = this.__f.get("start"); return v == null ? 0 : (Integer) v; }
	public int length() { Object v = this.__f.get("length"); return v == null ? 0 : (Integer) v; }
	public SDL_TextEditingEvent type(int p0) { this.__f.put("type", p0); return this; }
	public SDL_TextEditingEvent text(java.nio.ByteBuffer p0) { this.__f.put("text", p0); return this; }
	public SDL_TextEditingEvent start(int p0) { this.__f.put("start", p0); return this; }
	public SDL_TextEditingEvent length(int p0) { this.__f.put("length", p0); return this; }
	public SDL_TextEditingEvent set(int p0, long p1, int p2, java.nio.ByteBuffer p3, int p4, int p5) { return this; }
	public SDL_TextEditingEvent set(SDL_TextEditingEvent p0) { this.__f.put("set", p0); return this; }
	public static SDL_TextEditingEvent malloc() { return new SDL_TextEditingEvent(); }
	public static SDL_TextEditingEvent calloc() { return new SDL_TextEditingEvent(); }
	public static SDL_TextEditingEvent create() { return new SDL_TextEditingEvent(); }
	public static SDL_TextEditingEvent create(long p0) { return new SDL_TextEditingEvent(); }
	public static SDL_TextEditingEvent.Buffer malloc(int p0) { return new SDL_TextEditingEvent.Buffer(); }
	public static SDL_TextEditingEvent.Buffer calloc(int p0) { return new SDL_TextEditingEvent.Buffer(); }
	public static SDL_TextEditingEvent.Buffer create(int p0) { return new SDL_TextEditingEvent.Buffer(); }
	public static SDL_TextEditingEvent.Buffer create(long p0, int p1) { return new SDL_TextEditingEvent.Buffer(); }
	public static SDL_TextEditingEvent malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_TextEditingEvent(); }
	public static SDL_TextEditingEvent calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_TextEditingEvent(); }
	public static SDL_TextEditingEvent.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_TextEditingEvent.Buffer(); }
	public static SDL_TextEditingEvent.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_TextEditingEvent.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_TextEditingEvent> {
		private final java.util.ArrayList<SDL_TextEditingEvent> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_TextEditingEvent get(int i) { while (items.size() <= i) items.add(new SDL_TextEditingEvent()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_TextEditingEvent> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}
		public int type() { return 0; }
		public java.nio.ByteBuffer text() { return null; }
		public java.lang.String textString() { return null; }
		public int start() { return 0; }
		public int length() { return 0; }
		public SDL_TextEditingEvent.Buffer type(int p0) { return this; }
		public SDL_TextEditingEvent.Buffer text(java.nio.ByteBuffer p0) { return this; }
		public SDL_TextEditingEvent.Buffer start(int p0) { return this; }
		public SDL_TextEditingEvent.Buffer length(int p0) { return this; }
	}
}
