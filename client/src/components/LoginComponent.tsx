import { useState } from "react"

function LoginComponent() {
    const [userName, SetUserName] = useState("");
    const [password, setPassword] = useState("");
    // const [password, setPassword] = useState("");
    const handleLogin = (e) => {
        e.preventDefault()
        console.log(userName)
    }

    return (
        <form onSubmit={(e) => handleLogin(e)}
        className="m-auto bg-[#153243] px-5 py-5 rounded-2xl w-[310px] sm:w-[330px] md:w-[360px]"
        >
            <p className="text-center text-lg font-medium text-slate-200">Login</p>
            <label className="block">
                <span className="block text-sm font-medium text-slate-300">Username</span>
                <input required={true} type="text" value={userName} onChange={(e) => SetUserName(e.target.value)}
                    className="mt-1 block w-full px-3 py-2 bg-white border border-slate-300 rounded-md text-sm shadow-sm placeholder-slate-400
      focus:outline-none focus:border-sky-500 focus:ring-1 focus:ring-sky-500
      text-black
    "/>
            </label>
            <label className="block">
                <span className="block text-sm font-medium text-slate-300">Password</span>
                <input required={true} type="text" value={password} onChange={(e) => setPassword(e.target.value)}
                    className="mt-1 block w-full px-3 py-2 bg-white border border-slate-300 rounded-md text-sm shadow-sm placeholder-slate-400
      focus:outline-none focus:border-sky-500 focus:ring-1 focus:ring-sky-500
      text-black
    "/>
            </label>
            <button className="bg-primary mt-2" type="submit"> login</button>

        </form>
    )
}

export default LoginComponent