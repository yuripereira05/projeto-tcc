from main import app
from flask import render_template
from flask import Flask, redirect, request

@app.route("/")
def homepage():
    return render_template("site.html")

# @app.route("/telainicial")
# def pagi():
#     return render_template("site.html")


# @app.route("/template")
# def pagi():
#     return render_template("template.html")


# @app.route('/template', methods=['POST'])
# def login():
#     login = request.form.get('Login')
#     senha = request.form.get('Senha')

#     if login == 'admin' and senha == '1234':
#         return redirect('/telainicial')
#     else:
#         return "Usuário ou senha inválidos", 401