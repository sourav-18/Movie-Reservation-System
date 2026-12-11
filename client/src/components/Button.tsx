import type { ButtonHTMLAttributes, ReactNode } from "react"

const buttonVariants = {
    primary: "text-gray-50 bg-cyan-700 hover:bg-cyan-800",
    secondary: "text-gray-50 bg-blue-700 hover:bg-blue-800 hover:text-gray-900",
    link: "group/link text-gray-100"
}

const buttonSizes = {
    lg: "px-4 py-3 rounded-none text-base",
    md: "px-3 py-2 rounded-none text-sm",
}

type CommonProps = {
    variant: keyof typeof buttonVariants,
    size?: string,
    classes?: string,
    children: ReactNode
}

type ButtonProps = {
    element?: "button"
} & Omit<ButtonHTMLAttributes<HTMLButtonElement>, "className"> &
    CommonProps

type AnchorProps = {
    element: 'a',
    href: string,
    isExternal?: boolean
} & Omit<ButtonHTMLAttributes<HTMLButtonElement>, "className"> &
    CommonProps

type Props = ButtonProps | AnchorProps

function Button({ children }: { children: ReactNode }) {
    return (
        <span className="relative inline-block group-hover:link:underline group-hover:link:underline-offset-4">
            {children}
        </span>
    )
}

export default Button