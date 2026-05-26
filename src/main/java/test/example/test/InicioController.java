package test.example.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

	@GetMapping(value = "/", produces = "text/html")
	public String inicio() {
		return """
				<!DOCTYPE html>
				<html lang=\"es\">
				<head>
					<meta charset=\"UTF-8\">
					<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">
					<title>Hola mundo</title>
					<style>
						* {
							box-sizing: border-box;
						}

						body {
							margin: 0;
							min-height: 100vh;
							display: grid;
							place-items: center;
							font-family: Arial, Helvetica, sans-serif;
							background: radial-gradient(circle at top left, #8b5cf6, transparent 35%),
								linear-gradient(135deg, #020617, #0f172a 45%, #111827);
							overflow: hidden;
						}

						.contenedor {
							position: relative;
							padding: 48px 64px;
							border: 1px solid rgba(255, 255, 255, 0.18);
							border-radius: 28px;
							background: rgba(255, 255, 255, 0.08);
							box-shadow: 0 24px 80px rgba(0, 0, 0, 0.45);
							backdrop-filter: blur(16px);
							animation: aparecer 1.1s ease-out both, flotar 3s ease-in-out infinite;
						}

						.contenedor::before {
							content: \"\";
							position: absolute;
							inset: -2px;
							z-index: -1;
							border-radius: 30px;
							background: linear-gradient(120deg, #22d3ee, #a78bfa, #f472b6, #22d3ee);
							background-size: 300%;
							animation: brillo 5s linear infinite;
						}

						h1 {
							margin: 0;
							font-size: clamp(4rem, 13vw, 11rem);
							font-weight: 900;
							letter-spacing: -0.08em;
							line-height: 0.9;
							color: white;
							text-align: center;
							text-shadow: 0 0 22px rgba(34, 211, 238, 0.7), 0 10px 40px rgba(0, 0, 0, 0.5);
							animation: pulso 2s ease-in-out infinite;
						}

						span {
							display: block;
							margin-top: 18px;
							color: #c4b5fd;
							font-size: clamp(1rem, 3vw, 1.4rem);
							text-align: center;
							letter-spacing: 0.25em;
							text-transform: uppercase;
						}

						@keyframes aparecer {
							from {
								opacity: 0;
								transform: translateY(28px) scale(0.94);
							}
							to {
								opacity: 1;
								transform: translateY(0) scale(1);
							}
						}

						@keyframes flotar {
							0%, 100% {
								transform: translateY(0);
							}
							50% {
								transform: translateY(-14px);
							}
						}

						@keyframes pulso {
							0%, 100% {
								transform: scale(1);
							}
							50% {
								transform: scale(1.04);
							}
						}

						@keyframes brillo {
							to {
								background-position: 300% center;
							}
						}
					</style>
				</head>
				<body>
					<main class=\"contenedor\">
						<h1>Hola mundo</h1>
						<span>Spring Boot</span>
					</main>
				</body>
				</html>
				""";
	}
}
