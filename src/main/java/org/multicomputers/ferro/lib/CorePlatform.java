/*******************************************************************************
 * Copyright (c) 2009-2011 Luaj.org. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 ******************************************************************************/
package org.multicomputers.ferro.lib;

import org.multicomputers.ferro.Globals;
import org.multicomputers.ferro.LoadState;
import org.multicomputers.ferro.compiler.LuaC;

/**
 * The {@link CorePlatform} class is a convenience class to
 * standardize how globals tables are initialized for the JSE platform.
 * <p>
 * It is used to allocate either a set of standard globals using
 * {@link #standardGlobals()} or debug globals using {@link #debugGlobals()}
 * <p>
 * A simple example of initializing globals and using them from Java is:
 *
 * <pre>
 * {
 * 	&#64;code
 * 	Globals globals = JsePlatform.standardGlobals();
 * 	globals.get("print").call(LuaValue.valueOf("hello, world"));
 * }
 * </pre>
 * <p>
 * Once globals are created, a simple way to load and run a script is:
 *
 * <pre>
 *  {@code
 * globals.load( new FileInputStream("main.lua"), "main.lua" ).call();
 * }
 * </pre>
 * <p>
 * although {@code require} could also be used:
 *
 * <pre>
 *  {@code
 * globals.get("require").call(LuaValue.valueOf("main"));
 * }
 * </pre>
 *
 * For this to succeed, the file "main.lua" must be in the current directory or
 * a resource. See {@link org.multicomputers.ferro.lib.jse.JseBaseLib} for details on
 * finding scripts using {@link ResourceFinder}.
 * <p>
 * The standard globals will contain all standard libraries plus
 * {@code luajava}:
 * <ul>
 * <li>{@link Globals}</li>
 * <li>{@link org.multicomputers.ferro.lib.jse.JseBaseLib}</li>
 * <li>{@link PackageLib}</li>
 * <li>{@link Bit32Lib}</li>
 * <li>{@link TableLib}</li>
 * <li>{@link StringLib}</li>
 * <li>{@link CoroutineLib}</li>
 * <li>{@link org.multicomputers.ferro.lib.jse.JseMathLib}</li>
 * <li>{@link org.multicomputers.ferro.lib.jse.JseIoLib}</li>
 * <li>{@link org.multicomputers.ferro.lib.jse.JseOsLib}</li>
 * <li>{@link org.multicomputers.ferro.lib.jse.LuajavaLib}</li>
 * </ul>
 * In addition, the {@link LuaC} compiler is installed so lua files may be
 * loaded in their source form.
 * <p>
 * The debug globals are simply the standard globals plus the {@code debug}
 * library {@link DebugLib}.
 * <p>
 * The class ensures that initialization is done in the correct order.
 *
 * @see Globals
 * @see org.multicomputers.ferro.lib.jme.JmePlatform
 */
public class CorePlatform {

	/**
	 * Create a standard set of globals for JSE including all the libraries.
	 *
	 * @return Table of globals initialized with the standard JSE libraries
	 * @see #debugGlobals()
	 * @see CorePlatform
	 * @see org.multicomputers.ferro.lib.jme.JmePlatform
	 */
	public static Globals standardGlobals() {
		Globals globals = new Globals();
		globals.load(new BaseLib());
		globals.load(new Bit32Lib());
		globals.load(new TableLib());
		globals.load(new StringLib());
		globals.load(new CoroutineLib());
		globals.load(new MathLib());
		LoadState.install(globals);
		LuaC.install(globals);
        System.out.println("Hello from Ferro!");
		return globals;
	}

	/**
	 * Create standard globals including the {@link DebugLib} library.
	 *
	 * @return Table of globals initialized with the standard JSE and debug
	 *         libraries
	 * @see #standardGlobals()
	 * @see CorePlatform
	 * @see org.multicomputers.ferro.lib.jme.JmePlatform
	 * @see DebugLib
	 */
	public static Globals debugGlobals() {
		Globals globals = standardGlobals();
		globals.load(new DebugLib());
		return globals;
	}
}
