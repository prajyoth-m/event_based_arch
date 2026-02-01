import React from "react";
import { Button, Card, CardActions, CardContent, CardHeader, TextField, InputAdornment, IconButton } from "@mui/material";
import { Visibility, VisibilityOff } from "@mui/icons-material";

interface LoginProps {

}

interface LoginState {
    email: string;
    password: string;
    showPassword: boolean;
}

class Login extends React.Component<LoginProps, LoginState> {

    constructor(props: LoginProps) {
        super(props);
        this.state = {
            email: '',
            password: '',
            showPassword: false
        };
    }

    dologin = () => {
        console.log('Login attempt with:', { email: this.state.email, password: this.state.password });
        // Add your login logic here
    }

    render() {

        return (
            <div>
                <Card sx={{ minWidth: 600, margin: 'auto' }}>
                    <CardHeader
                        title="Login"
                        subheader="Login to your account"
                    />
                    <CardContent>
                        <form>
                            <TextField
                                label="Email"
                                type="email"
                                variant="outlined"
                                fullWidth
                                margin="normal"
                                value={this.state.email}
                                onChange={(e) => this.setState({ email: e.target.value })}
                            />
                            <TextField
                                label="Password"
                                type={this.state.showPassword ? "text" : "password"}
                                variant="outlined"
                                fullWidth
                                margin="normal"
                                value={this.state.password}
                                onChange={(e) => this.setState({ password: e.target.value })}
                                slotProps={{
                                    input: {
                                        endAdornment: (
                                            <InputAdornment position="end">
                                                <IconButton
                                                    onClick={() => this.setState({ showPassword: !this.state.showPassword })}
                                                    edge="end"
                                                >
                                                    {this.state.showPassword ? <VisibilityOff /> : <Visibility />}
                                                </IconButton>
                                            </InputAdornment>
                                        )
                                    }
                                }}
                            />
                        </form>
                    </CardContent>
                    <CardActions>
                        <Button
                            variant="contained"
                            color="primary"
                            fullWidth
                            onClick={this.dologin}
                        >
                            Login
                        </Button>
                    </CardActions>
                </Card>
            </div>
        );
    }
}

export default Login;